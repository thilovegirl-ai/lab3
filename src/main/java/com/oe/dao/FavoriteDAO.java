package com.oe.dao;
import com.oe.config.DatabaseConfig;
import com.oe.entity.Video;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FavoriteDAO {
    
    // Thêm video vào danh sách yêu thích
    public boolean addFavorite(String userId, String videoId) {
        String sql = "INSERT INTO Favorites (UserId, VideoId) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, videoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Xóa khỏi danh sách yêu thích
    public boolean removeFavorite(String userId, String videoId) {
        String sql = "DELETE FROM Favorites WHERE UserId = ? AND VideoId = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, videoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Kiểm tra đã yêu thích chưa
    public boolean isFavorite(String userId, String videoId) {
        String sql = "SELECT COUNT(*) FROM Favorites WHERE UserId = ? AND VideoId = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, videoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Lấy danh sách video yêu thích của user
    public List<Video> getUserFavorites(String userId) {
        List<Video> favorites = new ArrayList<>();
        String sql = "SELECT v.* FROM Videos v " +
                    "INNER JOIN Favorites f ON v.Id = f.VideoId " +
                    "WHERE f.UserId = ? AND v.IsActive = 1 " +
                    "ORDER BY f.LikedDate DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Video video = new Video();
                video.setId(rs.getString("Id"));
                video.setTitle(rs.getString("Title"));
                video.setPoster(rs.getString("Poster"));
                video.setViews(rs.getInt("Views"));
                video.setDescription(rs.getString("Description"));
                video.setVideoUrl(rs.getString("VideoUrl"));
                favorites.add(video);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return favorites;
    }
}
