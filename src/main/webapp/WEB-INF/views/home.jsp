<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang chủ - OE Entertainment</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .video-card {
            margin-bottom: 30px;
            transition: transform 0.3s;
            cursor: pointer;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }
        .video-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 20px rgba(0,0,0,0.2);
        }
        .poster-img {
            width: 100%;
            height: 200px;
            object-fit: cover;
        }
        .navbar {
            margin-bottom: 30px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        footer {
            background-color: #343a40;
            color: white;
            padding: 20px 0;
            margin-top: 50px;
            text-align: center;
        }
    </style>
</head>
<body>
    <!-- Header -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/home">
                <strong>🎬 ONLINE ENTERTAINMENT</strong>
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/favorites">❤️ MY FAVORITES</a>
                    </li>
                    <c:choose>
                        <c:when test="${not empty sessionScope.user}">
                            <li class="nav-item dropdown">
                                <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                                    👤 ${sessionScope.user.fullname}
                                </a>
                                <ul class="dropdown-menu">
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/edit-profile">✏️ Edit Profile</a></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/change-password">🔑 Change Password</a></li>
                                    <li><hr class="dropdown-divider"></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/logout">🚪 Logout</a></li>
                                </ul>
                            </li>
                        </c:when>
                        <c:otherwise>
                            <li class="nav-item dropdown">
                                <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                                    👤 MY ACCOUNT
                                </a>
                                <ul class="dropdown-menu">
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/login">🔐 Login</a></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/register">📝 Registration</a></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/forgot-password">❓ Forgot Password</a></li>
                                </ul>
                            </li>
                        </c:otherwise>
                    </c:choose>
                    <c:if test="${sessionScope.isAdmin}">
                        <li class="nav-item">
                            <a class="nav-link text-warning" href="${pageContext.request.contextPath}/admin/videos">⚙️ ADMIN</a>
                        </li>
                    </c:if>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Main Content -->
    <div class="container">
        <div class="row">
            <c:forEach items="${videos}" var="video">
                <div class="col-md-4">
                    <div class="card video-card">
                        <img src="${video.poster}" class="poster-img" alt="${video.title}" 
                             onclick="window.location.href='${pageContext.request.contextPath}/detail?id=${video.id}'">
                        <div class="card-body">
                            <h5 class="card-title">${video.title}</h5>
                            <p class="card-text text-muted">👁️ Lượt xem: ${video.views}</p>
                            <button class="btn btn-outline-danger btn-sm btn-like" data-video-id="${video.id}">
                                ❤️ Like
                            </button>
                            <button class="btn btn-outline-success btn-sm btn-share" data-video-id="${video.id}">
                                📤 Share
                            </button>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
        
        <c:if test="${empty videos}">
            <div class="alert alert-info text-center">
                Chưa có video nào. Vui lòng quay lại sau!
            </div>
        </c:if>
    </div>

    <!-- Footer -->
    <footer>
        <div class="container">
            <p>&copy; 2024 OE Entertainment - Giải trí cho mọi nhà</p>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Xử lý Like
        document.querySelectorAll('.btn-like').forEach(button => {
            button.addEventListener('click', function(e) {
                e.stopPropagation();
                const videoId = this.dataset.videoId;
                
                fetch('${pageContext.request.contextPath}/like', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded',
                    },
                    body: 'videoId=' + videoId + '&action=like'
                })
                .then(response => response.json())
                .then(data => {
                    if (data.success) {
                        alert('✅ Đã thêm vào danh sách yêu thích!');
                        this.textContent = '❤️ Đã thích';
                        this.disabled = true;
                    } else {
                        alert('⚠️ Vui lòng đăng nhập để sử dụng chức năng này!');
                        window.location.href = '${pageContext.request.contextPath}/login';
                    }
                })
                .catch(error => {
                    console.error('Error:', error);
                });
            });
        });
        
        // Xử lý Share
        document.querySelectorAll('.btn-share').forEach(button => {
            button.addEventListener('click', function(e) {
                e.stopPropagation();
                const videoId = this.dataset.videoId;
                window.location.href = '${pageContext.request.contextPath}/share?videoId=' + videoId;
            });
        });
    </script>
</body>
</html>