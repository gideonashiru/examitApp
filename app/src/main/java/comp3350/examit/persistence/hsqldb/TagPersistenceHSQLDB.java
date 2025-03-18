package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.TagPersistence;
public class TagPersistenceHSQLDB implements TagPersistence {

    private final String dbPath;

    public TagPersistenceHSQLDB(final String dbPath) {
        this.dbPath = dbPath;
    }

    // Helper method to establish a connection
    private Connection connection() throws SQLException {
        // Adjust the connection string to match your setup
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    @Override
    public Tag getTagById(int tagId) {
        Tag result = null;

        final String query = "SELECT * FROM materialTags WHERE tagId = ?";
        try (final Connection c = connection();
             final PreparedStatement ps = c.prepareStatement(query)) {

            ps.setInt(1, tagId);

            try (final ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int tId = rs.getInt("tagId");
                    String materialId = rs.getString("materialId");
                    String tagText = rs.getString("tag");
                    result = new Tag(tId, materialId, tagText);
                }
            }
        } catch (final SQLException e) {
            // If you have a custom PersistenceException, use it; otherwise, handle the error as you prefer.
            throw new PersistenceException("Error getting tag by ID", e);
        }

        return result;
    }

    @Override
    public List<Tag> getTagsByMaterialId(String materialId) {
        List<Tag> tags = new ArrayList<>();

        final String query = "SELECT * FROM materialTags WHERE materialId = ?";
        try (final Connection c = connection();
             final PreparedStatement ps = c.prepareStatement(query)) {

            ps.setString(1, materialId);

            try (final ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int tagId = rs.getInt("tagId");
                    String matId = rs.getString("materialId");
                    String tagText = rs.getString("tag");
                    tags.add(new Tag(tagId, matId, tagText));
                }
            }
        } catch (final SQLException e) {
            throw new PersistenceException("Error getting tags by material ID", e);
        }

        return tags;
    }

    @Override
    public boolean insertTag(Tag tag) {
        boolean success = false;

        final String query = "INSERT INTO materialTags (materialId, tag) VALUES (?, ?)";
        try (final Connection c = connection();
             final PreparedStatement ps = c.prepareStatement(query)) {

            ps.setString(1, tag.getMaterialId());
            ps.setString(2, tag.getTag());

            int rowCount = ps.executeUpdate();
            success = (rowCount == 1);

        } catch (final SQLException e) {
            throw new PersistenceException("Error inserting tag", e);
        }

        return success;
    }

    @Override
    public boolean updateTag(Tag tag) {
        boolean success = false;

        final String query = "UPDATE materialTags SET materialId = ?, tag = ? WHERE tagId = ?";
        try (final Connection c = connection();
             final PreparedStatement ps = c.prepareStatement(query)) {

            ps.setString(1, tag.getMaterialId());
            ps.setString(2, tag.getTag());
            ps.setInt(3, tag.getTagId());

            int rowCount = ps.executeUpdate();
            success = (rowCount == 1);

        } catch (final SQLException e) {
            throw new PersistenceException("Error updating tag", e);
        }

        return success;
    }

    @Override
    public boolean deleteTag(int tagId) {
        boolean success = false;

        final String query = "DELETE FROM materialTags WHERE tagId = ?";
        try (final Connection c = connection();
             final PreparedStatement ps = c.prepareStatement(query)) {

            ps.setInt(1, tagId);

            int rowCount = ps.executeUpdate();
            success = (rowCount == 1);

        } catch (final SQLException e) {
            throw new PersistenceException("Error deleting tag", e);
        }

        return success;
    }
}
