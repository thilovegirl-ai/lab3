package com.oe.servlet;
import com.oe.dao.FavoriteDAO;
import com.oe.dao.VideoDAO;
import com.oe.entity.Video;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/detail")
public class VideoDetailServlet extends HttpServlet {
    private VideoDAO videoDAO;
    private FavoriteDAO favoriteDAO;
    
    @Override
    public void init() {
        videoDAO = new VideoDAO();
        favoriteDAO = new FavoriteDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String videoId = request.getParameter("id");
        
        if (videoId == null || videoId.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        
        // Lấy video
        Video video = videoDAO.findById(videoId);
        if (video == null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        
        // Tăng lượt xem
        videoDAO.incrementViews(videoId);
        
        // Kiểm tra đã yêu thích chưa (nếu đã đăng nhập)
        HttpSession session = request.getSession(false);
        boolean isFavorited = false;
        if (session != null && session.getAttribute("user") != null) {
            String userId = (String) session.getAttribute("userId");
            isFavorited = favoriteDAO.isFavorite(userId, videoId);
        }
        
        // Lấy video gợi ý
        List<Video> suggestedVideos = videoDAO.findTop6Videos();
        
        request.setAttribute("video", video);
        request.setAttribute("isFavorited", isFavorited);
        request.setAttribute("suggestedVideos", suggestedVideos);
        
        request.getRequestDispatcher("/WEB-INF/views/detail.jsp").forward(request, response);
    }
}