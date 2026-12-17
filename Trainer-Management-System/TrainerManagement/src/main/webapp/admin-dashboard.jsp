<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
    if (session.getAttribute("role") == null ||
        !"ADMIN".equals(session.getAttribute("role"))) {

        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard | TrainerHub</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body class="admin-body">

    <!-- SIDEBAR -->
    <aside class="admin-sidebar">

        <div class="sidebar-brand">
            <div class="brand-icon">T</div>

            <div>
                <h2>TrainerHub</h2>
                <p>Management Portal</p>
            </div>
        </div>

        <p class="sidebar-section">MAIN MENU</p>

        <a href="${pageContext.request.contextPath}/admin/dashboard"
           class="sidebar-link active">
            <span>▦</span>
            Dashboard
        </a>

        <a href="${pageContext.request.contextPath}/admin/trainers"
           class="sidebar-link">
            <span>♙</span>
            Manage Trainers
        </a>

        <a href="${pageContext.request.contextPath}/admin/records"
           class="sidebar-link">
            <span>▤</span>
            Trainer Records
        </a>

        <div class="sidebar-bottom">

            <div class="admin-profile">
                <div class="profile-avatar">A</div>

                <div>
                    <h4>Administrator</h4>
                    <p>Admin Account</p>
                </div>
            </div>

            <form action="${pageContext.request.contextPath}/logout"
                  method="post">

                <button type="submit" class="sidebar-logout">
                    ↪ Logout
                </button>

            </form>

        </div>

    </aside>


    <!-- MAIN CONTENT -->
    <main class="admin-main">

        <!-- TOPBAR -->
        <header class="admin-topbar">

            <div>
                <h3>Dashboard Overview</h3>
                <p>Welcome to your management workspace</p>
            </div>

            <div class="topbar-user">
                <div class="profile-avatar">A</div>
                <span>Admin</span>
            </div>

        </header>


        <!-- DASHBOARD CONTENT -->
        <section class="admin-content">

            <!-- WELCOME BANNER -->
            <div class="welcome-banner">

                <div>
                    <span class="welcome-label">
                        ADMINISTRATOR
                    </span>

                    <h1>Welcome back, Admin!</h1>

                    <p>
                        Manage your trainers and keep everything organized.
                    </p>
                </div>

                <div class="welcome-icon">✦</div>

            </div>


            <!-- DASHBOARD OVERVIEW -->
            <div class="section-heading">

                <h2>Dashboard Overview</h2>

                <p>
                    Here's a summary of your trainer management system.
                </p>

            </div>


            <!-- STATISTICS -->
            <div class="stats-grid">

                <!-- TOTAL TRAINERS -->
                <div class="stat-card">

                    <div class="stat-top">
                        <span>Total Trainers</span>

                        <div class="stat-icon blue">♙</div>
                    </div>

                    <h2>${totalTrainers}</h2>

                    <p>Registered trainers</p>

                </div>


                <!-- MANAGEMENT -->
                <div class="stat-card">

                    <div class="stat-top">
                        <span>Management</span>

                        <div class="stat-icon purple">▦</div>
                    </div>

                    <h2>Active</h2>

                    <p>Trainer management portal</p>

                </div>


                <!-- QUICK ACCESS -->
                <div class="stat-card">

                    <div class="stat-top">
                        <span>Quick Access</span>

                        <div class="stat-icon green">✓</div>
                    </div>

                    <h2>Admin</h2>

                    <p>System administrator access</p>

                </div>

            </div>


            <!-- QUICK ACTIONS -->
            <div class="section-heading">

                <h2>Quick Actions</h2>

                <p>Choose what you want to do next.</p>

            </div>


            <div class="action-grid">

                <!-- MANAGE TRAINERS -->
                <a href="${pageContext.request.contextPath}/admin/trainers"
                   class="action-card">

                    <div class="action-icon">♙</div>

                    <h3>Manage Trainers</h3>

                    <p>
                        Add, search, update and delete trainer information.
                    </p>

                    <span>Open Management →</span>

                </a>


                <!-- TRAINER RECORDS -->
                <a href="${pageContext.request.contextPath}/admin/records"
                   class="action-card">

                    <div class="action-icon purple-action">▤</div>

                    <h3>Trainer Records</h3>

                    <p>
                        View all registered trainer information.
                    </p>

                    <span>View Records →</span>

                </a>

            </div>


            <!-- FOOTER -->
            <footer class="admin-footer">

                © 2026 TrainerHub. All rights reserved.

            </footer>

        </section>

    </main>

</body>
</html>