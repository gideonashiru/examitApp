package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.business.FlashCardManager;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.persistence.FlashCardPersistence;

public class FlashCardPersistenceHSQLDB implements FlashCardPersistence {

    private final String dbPath;

    public FlashCardPersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    // Establish a connection to HSQLDB.
    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    // Retrieves all flashcard sets from the database.
    @Override
    public List<FlashCardSet> getFlashCardSets() {
        List<FlashCardSet> sets = new ArrayList<>();
        String sql = "SELECT fcs.setId, fcs.deckName, sm.owner " +
                "FROM flashCardSets fcs " +
                "JOIN studyMaterial sm ON fcs.setId = sm.materialId";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                int setId = rs.getInt("setId");
                String deckName = rs.getString("deckName");
                String owner = rs.getString("owner");
                // Create a FlashCardSet object.
                FlashCardSet set =  new FlashCardSet(deckName);
                // Optionally, if you have setters, update the set with its ID and owner.
                // e.g., set.setID(setId); set.setOwner(owner);
                sets.add(set);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sets;
    }

    // Retrieves flashcards belonging to a specific set by setId.
    @Override
    public ArrayList<FlashCard> getList(int setId) {

        ArrayList<FlashCard> flashcards = new ArrayList<>();
        String sql = "SELECT * FROM flashcards WHERE setId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, setId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    String question = rs.getString("question");
                    String answer = rs.getString("answer");
                    flashcards.add(new FlashCard(question, answer));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return flashcards;
    }

    // Inserts an individual flashcard for the specified set.
    @Override
    public boolean insertFlashCard(FlashCard flashCard, int setId) {
        String sql = "INSERT INTO flashcards (setId, question, answer) VALUES (?, ?, ?)";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, setId);
            pst.setString(2, flashCard.getQuestion());
            pst.setString(3, flashCard.getAnswer());
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Updates an existing flashcard.
    @Override
    public boolean updateFlashCard(FlashCard flashCard, int flashcardId) {
        String sql = "UPDATE flashcards SET question = ?, answer = ? WHERE flashcardId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, flashCard.getQuestion());
            pst.setString(2, flashCard.getAnswer());
            pst.setInt(3, flashcardId);
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Deletes a flashcard by its ID.
    @Override
    public boolean deleteFlashCard(int flashcardId) {
        String sql = "DELETE FROM flashcards WHERE flashcardId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, flashcardId);
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean isSetNameValid(String name) {

        String query = "SELECT COUNT(*) FROM PUBLIC.flashCardSets WHERE deckName = ?";

        try (Connection conn = connection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, name.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0; // Returns true if name exists
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false; // Default to false


    }

    @Override
    public void removeCardSet(FlashCardSet cardSet) {

    }

    // --- Methods below complete the interface.

    // Inserts a flashcard given a FlashCard object and the flashcard set.
    @Override
    public void insertFlashcard(final FlashCard card, final FlashCardSet cardSet) {
        // Assume cardSet has already been inserted and has a valid set ID.
        // For example, if FlashCardSet has a method getID() that returns its database ID:
        int setId = Integer.parseInt(cardSet.getID()); // this should be implemented in the flashcardset class
        insertFlashCard(card, setId);
    }

    // Inserts a new flashcard set.
    @Override
    public void insertCardSet(final FlashCardSet cardSet) {
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);
            // Step 1: Insert into studyMaterial table with materialType = 1 (flashcard set)
            String sqlStudy = "INSERT INTO studyMaterial (owner, materialType) VALUES (?, ?)";
            PreparedStatement pstStudy = conn.prepareStatement(sqlStudy, Statement.RETURN_GENERATED_KEYS);
            pstStudy.setString(1, cardSet.getOwner()); // Ensure FlashCardSet has a getOwner() method.
            pstStudy.setInt(2, 1); // 1 indicates flashcard set.
            int affected = pstStudy.executeUpdate();
            if (affected == 0) {
                conn.rollback();
                return;
            }
            int generatedId = 0;
            try (ResultSet rs = pstStudy.getGeneratedKeys()) {
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                } else {
                    conn.rollback();
                    return;
                }
            }

            // Step 2: Insert into flashCardSets table with the generated ID.
            String sqlSet = "INSERT INTO flashCardSets (setId, deckName) VALUES (?, ?)";
            PreparedStatement pstSet = conn.prepareStatement(sqlSet);
            pstSet.setInt(1, generatedId);
            pstSet.setString(2, cardSet.getDeckName());
            if (pstSet.executeUpdate() == 0) {
                conn.rollback();
                return;
            }
            conn.commit();
            // Optionally, update cardSet's internal ID so it can be used later.
            //cardSet.setID(generatedId); // this must be implement setID(int id) in FlashCardSet.
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null)
                    conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
