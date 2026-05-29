package com.oe.servlet;
import com.oe.dao.VideoDAO;
import com.oe.entity.Video;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet({"/home", "/"})
public class HomeServlet extends HttpServlet {
    private VideoDAO videoDAO;
    
    @Override
    public void init() {
        videoDAO = new VideoDAO();
        System.out.println("HomeServlet initialized!");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Lấy 6 video hot nhất
        List<Video> videos = videoDAO.findTop6Videos();
        
        // Gửi dữ liệu sang JSP
        request.setAttribute("videos", videos);
        
        // Chuyển tiếp sang trang home.jsp
        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
    }
}