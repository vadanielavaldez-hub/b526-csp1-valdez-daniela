package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.model.Playlist;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlaylistRepositoryImpl implements PlaylistRepository {
    private final DbConnection dbConnection;

    public PlaylistRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public List<Playlist> findAllActive() {
        String sql = """
                SELECT p.id, p.name, p.user_id, p.is_archived, u.username
                FROM playlists p
                LEFT JOIN users u ON p.user_id = u.id
                WHERE p.is_archived = 0
                ORDER BY p.id
                """;
        return queryPlaylists(sql, null);
    }

    @Override
    public List<Playlist> findAllArchived() {
        String sql = """
                SELECT p.id, p.name, p.user_id, p.is_archived, u.username
                FROM playlists p
                LEFT JOIN users u ON p.user_id = u.id
                WHERE p.is_archived = 1
                ORDER BY p.id
                """;
        return queryPlaylists(sql, null);
    }

    @Override
    public boolean save(Playlist playlist) {
        String sql = "INSERT INTO playlists (name, user_id, is_archived) VALUES (?, ?, 0)";
        try (Connection conn = dbConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, playlist.getName());
            stmt.setInt(2, playlist.getUserId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (save playlist): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Playlist playlist) {
        String sql = "UPDATE playlists SET name = ?, user_id = ? WHERE id = ?";
        try (Connection conn = dbConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, playlist.getName());
            stmt.setInt(2, playlist.getUserId());
            stmt.setInt(3, playlist.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (update playlist): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM playlists WHERE id = ?";
        return executeUpdateById(sql, id, "deleteById");
    }

    @Override
    public boolean archiveById(int id) {
        String sql = "UPDATE playlists SET is_archived = 1 WHERE id = ?";
        return executeUpdateById(sql, id, "archiveById");
    }

    @Override
    public boolean restoreById(int id) {
        String sql = "UPDATE playlists SET is_archived = 0 WHERE id = ?";
        return executeUpdateById(sql, id, "restoreById");
    }

    @Override
    public List<Playlist> searchByName(String keyword) {
        String sql = """
                SELECT p.id, p.name, p.user_id, p.is_archived, u.username
                FROM playlists p
                LEFT JOIN users u ON p.user_id = u.id
                WHERE p.is_archived = 0 AND LOWER(p.name) LIKE LOWER(?)
                ORDER BY p.id
                """;
        return queryPlaylists(sql, "%" + keyword + "%");
    }

    private List<Playlist> queryPlaylists(String sql, String likeParam) {
        List<Playlist> playlists = new ArrayList<>();
        try (Connection conn = dbConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (likeParam != null) {
                stmt.setString(1, likeParam);
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    playlists.add(mapRowToPlaylist(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Repository Error (query playlists): " + e.getMessage());
        }
        return playlists;
    }

    private boolean executeUpdateById(String sql, int id, String action) {
        try (Connection conn = dbConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (" + action + "): " + e.getMessage());
            return false;
        }
    }

    private Playlist mapRowToPlaylist(ResultSet rs) throws SQLException {
        Playlist playlist = new Playlist();
        playlist.setId(rs.getInt("id"));
        playlist.setName(rs.getString("name"));
        playlist.setUserId(rs.getInt("user_id"));
        playlist.setArchived(rs.getInt("is_archived") == 1);
        playlist.setUsername(rs.getString("username"));
        return playlist;
    }
}