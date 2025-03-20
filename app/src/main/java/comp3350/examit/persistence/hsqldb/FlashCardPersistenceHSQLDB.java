package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.business.FlashCardSet;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.persistence.FlashCardPersistence;

public class FlashCardPersistenceHSQLDB implements FlashCardPersistence {

    private final String dbPath;

    public FlashCardPersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    // Establishes a connection to HSQLDB.
    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    @Override
    public FlashCardSet getFlashCardSetById(String setId) {
        FlashCardSet set = null;
        String sql = "SELECT fcs.setId, fcs.deckName, sm.owner " +
                "FROM flashCardSets fcs " +
                "JOIN studyMaterial sm ON fcs.setId = sm.materialId " +
                "WHERE fcs.setId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, setId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String deckName = rs.getString("deckName");
                    String owner = rs.getString("owner");
                    // Create a FlashCardSet using an appropriate constructor.
                    // For example, if your FlashCardSet has a constructor that takes (setId, owner, deckName):
                    set = new FlashCardSet(setId, owner, 1, deckName);
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving flashcard set by id: " + setId, e);
        }
        return set;
    }

    /**
     * Retrieves flashcards for a given flashcard set using its setId.
     */
    @Override
    public ArrayList<FlashCard> getList(String setId) {
        ArrayList<FlashCard> flashcards = new ArrayList<>();
        String sql = "SELECT * FROM flashcards WHERE setId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, setId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    int flashcardId = rs.getInt("flashcardId");
                    String question = rs.getString("question");
                    String answer = rs.getString("answer");
                    flashcards.add(new FlashCard(flashcardId, setId, question, answer));
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving flashcards for set " + setId, e);
        }
        return flashcards;
    }

    /**
     * Inserts a flashcard into the database.
     * This method takes both a FlashCard and its parent FlashCardSet.
     * It retrieves the set's unique ID as a string and inserts the flashcard.
     */
    @Override
    public void insertFlashcard(final FlashCard card, final FlashCardSet cardSet) {
        String setId = cardSet.getID();
        String sql = "INSERT INTO flashcards (setId, question, answer) VALUES (?, ?, ?)";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, setId);
            pst.setString(2, card.getQuestion());
            pst.setString(3, card.getAnswer());
            pst.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenceException("Error inserting flashcard for set " + setId, e);
        }
    }

    /**
     * Deletes a flashcard from the database by its flashcardId.
     */
    @Override
    public boolean removeFlashCard(int flashcardId) {
        String sql = "DELETE FROM flashcards WHERE flashcardId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, flashcardId);
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            throw new PersistenceException("Error deleting flashcard with id " + flashcardId, e);
        }
    }

    /**
     * Checks if a flashcard set name already exists in the database.
     * Returns true if the name exists.
     */
    @Override
    public boolean isSetNameValid(String name) {
        String query = "SELECT COUNT(*) FROM flashCardSets WHERE deckName = ?";
        try (Connection conn = connection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, name.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error checking validity of set name: " + name, e);
        }
        return false;
    }

    /**
     * Inserts a new flashcard set into the database.
     * This method inserts the common flashcard set data into the studyMaterial table
     * and the flashcard set–specific data into the flashCardSets table.
     */
    @Override
    public void insertCardSet(final FlashCardSet cardSet) {
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);
            // Step 1: Insert into studyMaterial table.
            // materialType = 1 indicates a flashcard set.
            String sqlStudy = "INSERT INTO studyMaterial (materialId, owner, title, materialType) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstStudy = conn.prepareStatement(sqlStudy)) {
                pstStudy.setString(1, cardSet.getID());
                pstStudy.setString(2, cardSet.getOwner());
                pstStudy.setString(3, cardSet.getDeckName());
                pstStudy.setInt(4, 1);
                int affected = pstStudy.executeUpdate();
                if (affected == 0) {
                    conn.rollback();
                    throw new PersistenceException("Failed to insert flashcard set into studyMaterial", null);
                }
            }
            // Step 2: Insert into flashCardSets table.
            String sqlSet = "INSERT INTO flashCardSets (setId, deckName) VALUES (?, ?)";
            try (PreparedStatement pstSet = conn.prepareStatement(sqlSet)) {
                pstSet.setString(1, cardSet.getID());
                pstSet.setString(2, cardSet.getDeckName());
                if (pstSet.executeUpdate() == 0) {
                    conn.rollback();
                    throw new PersistenceException("Failed to insert flashcard set into flashCardSets", null);
                }
            }
            conn.commit();
        } catch (SQLException e) {
            throw new PersistenceException("Error inserting flashcard set", e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    throw new PersistenceException("Error closing connection", e);
                }
            }
        }
    }

    /**
     * Removes a flashcard set from the database.
     * This method combines deletion from both flashCardSets and studyMaterial tables in a single transaction.
     */
    @Override
    public void removeCardSet(FlashCardSet cardSet) {
        String setId = cardSet.getID();
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);

            // Delete from flashCardSets table.
            String sqlSet = "DELETE FROM flashCardSets WHERE setId = ?";
            try (PreparedStatement pstSet = conn.prepareStatement(sqlSet)) {
                pstSet.setString(1, setId);
                int affectedSet = pstSet.executeUpdate();
                if (affectedSet == 0) {
                    conn.rollback();
                    throw new PersistenceException("Failed to remove flashcard set from flashCardSets", null);
                }
            }

            // Delete from studyMaterial table where materialType = 1 (flashcard set).
            String sqlStudy = "DELETE FROM studyMaterial WHERE materialId = ? AND materialType = 1";
            try (PreparedStatement pstStudy = conn.prepareStatement(sqlStudy)) {
                pstStudy.setString(1, setId);
                int affectedStudy = pstStudy.executeUpdate();
                if (affectedStudy == 0) {
                    conn.rollback();
                    throw new PersistenceException("Failed to remove flashcard set from studyMaterial", null);
                }
            }

            conn.commit();
        } catch (SQLException e) {
            throw new PersistenceException("Error removing flashcard set", e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    throw new PersistenceException("Error closing connection", e);
                }
            }
        }
    }

    /**
     * Retrieves all flashcard sets from the database.
     * Assumes that flashcard set IDs are stored as strings.
     */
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
                String setId = rs.getString("setId");
                String deckName = rs.getString("deckName");
                String owner = rs.getString("owner");
                // Create a FlashCardSet using a constructor that accepts (setId, owner, deckName).
                FlashCardSet set = new FlashCardSet(setId, owner, 1, deckName);
                sets.add(set);
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving flashcard sets", e);
        }
        return sets;
    }
}
