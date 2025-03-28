package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


import comp3350.examit.application.Services;
import comp3350.examit.objects.FlashCardSet;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.TagPersistence;

public class FlashCardPersistenceHSQLDB implements FlashCardPersistence {

    private final String dbPath;

    public FlashCardPersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    // Establish a connection to HSQLDB.
    public Connection connection() throws SQLException {
        try {
            return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            throw new PersistenceException("Error connecting to database", e);
        }
    }

    // Retrieves all flashcard sets belonging to the current user from the database.
    @Override
    public List<FlashCardSet> getCurrentUserFlashCardSets(String currUser) {

        List<FlashCardSet> cardSetsList = new ArrayList<>();
        String query = "SELECT setId, deckName, owner FROM flashCardSets fcs " + "JOIN studyMaterial sm ON fcs.setId = sm.materialId WHERE sm.owner = ?";

        try (Connection conn = connection(); PreparedStatement preparedStatement = conn.prepareStatement(query)) {

            preparedStatement.setString(1, currUser);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {

                String setId = rs.getString("setId");
                String deckName = rs.getString("deckName");
                String owner = rs.getString("owner");
                // Create a FlashCardSet object.
                FlashCardSet set = new FlashCardSet(setId, owner, 1, deckName);

                query = "SELECT * FROM flashcards WHERE setId = ?";

                try (PreparedStatement stmt2 = conn.prepareStatement(query)) {

                    stmt2.setString(1, setId); // Set the testId parameter

                    int cardID = 0;
                    try (ResultSet rs2 = stmt2.executeQuery()) { // Execute the query and retrieve results
                        while (rs2.next()) {

                            int flashcardID = rs2.getInt("flashcardId");
                            String question = rs2.getString("question");
                            String answer = rs2.getString("answer"); // Example column

                            FlashCard card = new FlashCard(question, answer, flashcardID);
                            cardID ++;
                            set.addFlashcard(card);
                        }
                        set.updateCardID(cardID);
                    }
                }
                cardSetsList.add(set);
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving flashcard sets for current user: " + currUser, e);
        }

        return cardSetsList;
    }

    public FlashCardSet getFlashCardFromMatId(String materialID) {

        FlashCardSet set = null;

        String query = "SELECT setId, deckName, owner FROM flashCardSets fcs " + "JOIN studyMaterial sm ON fcs.setId = sm.materialId WHERE sm.materialId = ?";

        try (Connection conn = connection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {

            preparedStatement.setString(1, materialID);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {

                String setId = rs.getString("setId");
                String deckName = rs.getString("deckName");
                String owner = rs.getString("owner");
                // Create a FlashCardSet object.
                set = new FlashCardSet(setId, owner, 1, deckName);

                query = "SELECT * FROM flashcards WHERE setId = ?";

                try (PreparedStatement stmt2 = conn.prepareStatement(query)) {

                    stmt2.setString(1, setId); // Set the setId parameter

                    try (ResultSet rs2 = stmt2.executeQuery()) { // Execute the query and retrieve results
                        while (rs2.next()) {

                            int flashcardID = rs2.getInt("flashcardId");
                            String question = rs2.getString("question");
                            String answer = rs2.getString("answer"); // Example column

                            FlashCard card = new FlashCard(question, answer, flashcardID);
                            set.addFlashcard(card);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving flashcard sets for material ID: " + materialID, e);
        }

        return set;
    }

    // Retrieves flashcards belonging to a specific set by setId.
    @Override
    public ArrayList<FlashCard> getList(int setId) {

        ArrayList<FlashCard> flashcards = new ArrayList<>();
        String sql = "SELECT * FROM flashcards WHERE setId = ?";
        try (Connection conn = connection(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, setId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    String question = rs.getString("question");
                    String answer = rs.getString("answer");
                    flashcards.add(new FlashCard(question, answer));
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving flashcards: ", e);
        }
        return flashcards;
    }

    // Inserts an individual flashcard for the specified set.
    @Override
    public void insertFlashcard(FlashCard flashCard, FlashCardSet cardSet) {
        String sql = "INSERT INTO flashcards VALUES (?, ?, ?, ?)";
        try (Connection conn = connection(); PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, flashCard.getCardID());
            pst.setString(2, cardSet.getID());
            pst.setString(3, flashCard.getQuestion());
            pst.setString(4, flashCard.getAnswer());
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenceException("Error inserting flashcard: " + flashCard.getQuestion(), e);
        }
    }

    // Updates an existing flashcard.
    @Override
    public void updateFlashCard(FlashCardSet set, FlashCard flashCard, String q, String a) {
        String sql = "UPDATE flashcards SET question = ?, answer = ? WHERE flashcardId = ? AND setId = ?";
        try (Connection conn = connection(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, q);
            pst.setString(2, a);
            pst.setInt(3, flashCard.getCardID());
            pst.setString(4, set.getID());

            pst.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenceException("Error updating edited flashcard: " + flashCard.getQuestion(), e);
        }

    }


    // Deletes a flashcard by its ID.
    @Override
    public void deleteFlashCard(FlashCardSet set, FlashCard card) {

        String sql = "DELETE FROM flashcards WHERE flashcardId = ? AND setId = ?";

        try (Connection conn = connection(); PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, card.getCardID());
            pst.setString(2, set.getID());

            pst.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenceException("Error deleting flashcard: " + card.getQuestion(), e);

        }

    }

    @Override
    public void removeCardSet(FlashCardSet cardSet) {

        String sql = "DELETE FROM studyMaterial WHERE materialId = ?";

        try (Connection conn = connection(); PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, cardSet.getID());
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenceException("Error deleting flash-card set: " + cardSet.getDeckName(), e);
        }
    }


    // Renames the flash cards set
    public void updateSetName(FlashCardSet set, String deckName) {

        String sql = "UPDATE flashcardSets SET deckName = ? WHERE setId = ?";

        try (Connection conn = connection(); PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, deckName);
            pst.setString(2, set.getID());

            pst.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenceException("Error updating flashcard set name: " + set.getDeckName(), e);
        }

    }

    // Inserts a new flashcard set.
    @Override
    public void insertCardSet(FlashCardSet cardSet) {

        Connection conn;
        try {
            conn = connection();

            // Step 1: Insert into studyMaterial table with materialType = 1 (flashcard set)
            String query = "INSERT INTO studyMaterial VALUES (?, ?, ?, ?);";
            PreparedStatement pstStudy = conn.prepareStatement(query);
            pstStudy.setString(1, cardSet.getID());
            pstStudy.setString(2, cardSet.getOwner()); // Ensure mocktest has a getOwner() method.
            pstStudy.setString(3, cardSet.getDeckName());
            pstStudy.setInt(4, 1);// 1 indicates that the study material is a flash card set type

            int affected = pstStudy.executeUpdate();
            if (affected == 0) {
                conn.rollback();
                return;
            }

            //INSERT TAG INTO STUDY MATERIALS
            TagPersistence tagDB = Services.getTagPersistence();
            for(Tag tag : cardSet.getTags()) {
                tagDB.insertTag(tag);
            }
            // Step 2: Insert into flashCardSets table with the generated ID.
            String sqlSet = "INSERT INTO flashCardSets VALUES (?, ?)";

            PreparedStatement pstSet = conn.prepareStatement(sqlSet);
            pstSet.setString(1, cardSet.getID());
            pstSet.setString(2, cardSet.getDeckName());

            if (pstSet.executeUpdate() == 0) {
                conn.rollback();
                return;
            }
            //Step 3: insert into flashcards table
            List<FlashCard> flashcards = cardSet.getflashCards();

            for (int i = 0; i < flashcards.size(); i++) {

                query = "INSERT INTO flashcards VALUES (?, ?, ?, ?)";

                try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {

                    preparedStatement.setInt(1, flashcards.get(i).getCardID());
                    preparedStatement.setString(2, cardSet.getID());
                    preparedStatement.setString(3, flashcards.get(i).getQuestion());
                    preparedStatement.setString(4, flashcards.get(i).getAnswer());

                    preparedStatement.executeUpdate();

                } catch (SQLException e) {
                    throw new PersistenceException("Error inserting flashcard: " + flashcards.get(i).getQuestion(), e);
                }

            }


        } catch (SQLException e) {
            throw new PersistenceException("Error inserting flashcard set: " + cardSet.getDeckName(), e);
        }

    }


}
