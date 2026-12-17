
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List,com.demo.model.Trainer" %>

<%
    if (session.getAttribute("role") == null ||
        !"ADMIN".equals(session.getAttribute("role"))) {

        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Trainer> trainers =
        (List<Trainer>) request.getAttribute("trainers");

    String keyword = (String) request.getAttribute("keyword");

    if (trainers == null) {
        trainers = new java.util.ArrayList<Trainer>();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Trainer Records | TrainerHub</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body class="admin-body">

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
           class="sidebar-link">
            <span>▦</span> Dashboard
        </a>

        <a href="${pageContext.request.contextPath}/admin/trainers"
           class="sidebar-link">
            <span>♙</span> Manage Trainers
        </a>

        <a href="${pageContext.request.contextPath}/admin/records"
           class="sidebar-link active">
            <span>▤</span> Trainer Records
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

    <main class="admin-main">

        <header class="admin-topbar">
            <div>
                <h3>Trainer Records</h3>
                <p>View and search registered trainers</p>
            </div>

            <div class="topbar-user">
                <div class="profile-avatar">A</div>
                <span>Admin</span>
            </div>
        </header>

        <section class="admin-content">

            <div class="welcome-banner">
                <div>
                    <span class="welcome-label">TRAINER MANAGEMENT</span>
                    <h1>Trainer Records</h1>
                    <p>View all registered trainers in one place.</p>
                </div>

                <div class="welcome-icon">✦</div>
            </div>

            <div class="section-heading">
                <h2>All Trainer Records</h2>
                <p>Search and view trainer details.</p>
            </div>

            <div class="stats-grid">

                <div class="stat-card">
                    <div class="stat-top">
                        <span>Total Trainers</span>
                        <div class="stat-icon blue">♙</div>
                    </div>

                    <h2><%= trainers.size() %></h2>
                    <p>Registered trainers</p>
                </div>

            </div>

            <div class="admin-panel">

                <div class="admin-list-header">
                    <div>
                        <h3>Trainer Information</h3>
                        <p>Complete list of registered trainers.</p>
                    </div>
                </div>

                <form class="admin-search-form"
                      action="${pageContext.request.contextPath}/admin/records"
                      method="get">

                    <input type="text"
                           name="keyword"
                           placeholder="Search by name, email or skills"
                           value="<%= keyword == null ? "" : keyword %>">

                    <button type="submit">Search</button>

                    <a class="admin-clear-btn"
                       href="${pageContext.request.contextPath}/admin/records">
                        Clear
                    </a>

                </form>

                <div class="admin-table-wrapper">

                    <table class="admin-data-table">

                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Trainer Name</th>
                                <th>Email</th>
                                <th>Technical Skills</th>
                                <th>Experience</th>
                                <th>Contact Number</th>
                                <th>Qualification</th>
                            </tr>
                        </thead>

                        <tbody>

                            <%
                                if (trainers.isEmpty()) {
                            %>

                                <tr>
                                    <td colspan="7" class="admin-empty">
                                        No trainer records found.
                                    </td>
                                </tr>

                            <%
                                } else {
                                    for (Trainer trainer : trainers) {
                            %>

                                <tr>
                                    <td><%= trainer.getTrainerId() %></td>
                                    <td><%= trainer.getTrainerName() %></td>
                                    <td><%= trainer.getEmail() %></td>
                                    <td><%= trainer.getTechnicalSkills() %></td>
                                    <td><%= trainer.getExperience() %> years</td>
                                    <td><%= trainer.getContactNumber() %></td>
                                    <td><%= trainer.getQualification() %></td>
                                </tr>

                            <%
                                    }
                                }
                            %>

                        </tbody>

                    </table>

                </div>

            </div>

            <footer class="admin-footer">
                © 2026 TrainerHub. All rights reserved.
            </footer>

        </section>

    </main>

</body>
</html>
