package com.oe.dao;
import com.oe.config.DatabaseConfig;
import com.oe.entity.Video;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VideoDAO {
    
    // Lấy 6 video có lượt xem cao nhất (trang chủ)
    public List<Video> findTop6Videos() {
        List<Video> videos = new ArrayList<>();
        String sql = "SELECT TOP 6 * FROM Videos WHERE IsActive = 1 ORDER BY Views DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                videos.add(mapResultSetToVideo(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return videos;
    }
    
    // Lấy video theo ID
    public Video findById(String id) {
        String sql = "SELECT * FROM Videos WHERE Id = ? AND IsActive = 1";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToVideo(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Tăng lượt xem
    public boolean incrementViews(String videoId) {
        String sql = "UPDATE Videos SET Views = Views + 1 WHERE Id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, videoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Lấy video có phân trang
    public List<Video> findAll(int offset, int limit) {
        List<Video> videos = new ArrayList<>();
        String sql = "SELECT * FROM Videos WHERE IsActive = 1 ORDER BY Views DESC OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, offset);
            ps.setInt(2, limit);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                videos.add(mapResultSetToVideo(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return videos;
    }
    public int count() {
        String sql = "SELECT COUNT(*) FROM Videos WHERE IsActive = 1";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    private Video mapResultSetToVideo(ResultSet rs) throws SQLException {
        Video video = new Video();
        video.setId(rs.getString("Id"));
        video.setTitle(rs.getString("Title"));
        video.setPoster(rs.getString("Poster"));
        video.setViews(rs.getInt("Views"));
        video.setDescription(rs.getString("Description"));
        video.setVideoUrl(rs.getString("VideoUrl"));
        video.setActive(rs.getBoolean("IsActive"));
        video.setCreatedAt(rs.getTimestamp("CreatedAt"));
        return video;
    }
}