
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.demo.model.Trainer" %>

<%
    if (session.getAttribute("role") == null ||
        !"ADMIN".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Trainer> trainers =
        (List<Trainer>) request.getAttribute("trainers");

    String keyword = request.getParameter("keyword");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Trainers | TrainerHub</title>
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
       class="sidebar-link active">
        <span>♙</span> Manage Trainers
    </a>

    <a href="${pageContext.request.contextPath}/admin/records"
       class="sidebar-link">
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

        <form action="${pageContext.request.contextPath}/logout" method="post">
            <button type="submit" class="sidebar-logout">↪ Logout</button>
        </form>
    </div>

</aside>

<main class="admin-main">

    <header class="admin-topbar">
        <div>
            <h3>Manage Trainers</h3>
            <p>Add, search and manage trainer information</p>
        </div>

        <div class="topbar-user">
            <div class="profile-avatar">A</div>
            <span>Admin</span>
        </div>
    </header>

    <section class="admin-content">

        <div class="welcome-banner">
            <div>
                <span class="welcome-label">ADMINISTRATION</span>
                <h1>Manage Trainers</h1>
                <p>Keep your trainer information organized in one place.</p>
            </div>
            <div class="welcome-icon">♙</div>
        </div>

        <% if (request.getAttribute("error") != null) { %>
            <div class="admin-error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>

        <div class="section-heading">
            <h2>Add New Trainer</h2>
            <p>Enter the trainer details below.</p>
        </div>

        <div class="admin-panel">

            <form action="${pageContext.request.contextPath}/admin/trainers"
                  method="post"
                  class="admin-form-grid">

                <input type="hidden" name="action" value="add">

                <div class="admin-form-group">
                    <label>Trainer Name</label>
                    <input type="text" name="trainerName"
                           placeholder="Enter trainer name" required>
                </div>

                <div class="admin-form-group">
                    <label>Email Address</label>
                    <input type="email" name="email"
                           placeholder="Enter email address" required>
                </div>

                <div class="admin-form-group">
                    <label>Technical Skills</label>
                    <input type="text" name="technicalSkills"
                           placeholder="Java, SQL, Spring Boot" required>
                </div>

                <div class="admin-form-group">
                    <label>Experience (Years)</label>
                    <input type="number" name="experience"
                           min="0" placeholder="Enter experience" required>
                </div>

                <div class="admin-form-group">
                    <label>Contact Number</label>
                    <input type="text" name="contactNumber"
                           placeholder="Enter contact number" required>
                </div>

                <div class="admin-form-group">
                    <label>Qualification</label>
                    <input type="text" name="qualification"
                           placeholder="Enter qualification" required>
                </div>

                <div class="admin-form-group">
                    <label>Password</label>
                    <input type="password" name="password"
                           placeholder="Create password" required>
                </div>

                <div class="admin-form-group admin-form-button">
                    <button type="submit" class="admin-primary-btn">
                        + Add Trainer
                    </button>
                </div>

            </form>

        </div>

        <div class="section-heading">
            <h2>Trainer List</h2>
            <p>Search and manage registered trainers.</p>
        </div>

        <div class="admin-panel">

            <div class="admin-list-header">
                <div>
                    <h3>All Trainers</h3>
                    <p>Total trainers: <%= trainers == null ? 0 : trainers.size() %></p>
                </div>

                <form action="${pageContext.request.contextPath}/admin/trainers"
                      method="get" class="admin-search-form">

                    <input type="text" name="keyword"
                           value="<%= keyword == null ? "" : keyword %>"
                           placeholder="Search name, email or skills">

                    <button type="submit" class="admin-primary-btn">
                        Search
                    </button>

                    <a href="${pageContext.request.contextPath}/admin/trainers"
                       class="admin-clear-btn">Clear</a>
                </form>
            </div>

            <div class="admin-table-wrapper">

                <table class="admin-data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Skills</th>
                            <th>Experience</th>
                            <th>Contact</th>
                            <th>Qualification</th>
                            <th>Actions</th>
                        </tr>
                    </thead>

                    <tbody>

                    <% if (trainers != null && !trainers.isEmpty()) {
                        for (Trainer t : trainers) { %>

                        <tr>
                            <td><%= t.getTrainerId() %></td>
                            <td><%= t.getTrainerName() %></td>
                            <td><%= t.getEmail() %></td>
                            <td><%= t.getTechnicalSkills() %></td>
                            <td><%= t.getExperience() %> Years</td>
                            <td><%= t.getContactNumber() %></td>
                            <td><%= t.getQualification() %></td>

                            <td>
                                <form action="${pageContext.request.contextPath}/admin/trainers"
                                      method="post"
                                      onsubmit="return confirm('Are you sure you want to delete this trainer?');">

                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="trainerId"
                                           value="<%= t.getTrainerId() %>">

                                    <button type="submit" class="admin-delete-btn">
                                        Delete
                                    </button>
                                </form>
                            </td>
                        </tr>

                    <%  }
                       } else { %>

                        <tr>
                            <td colspan="8" class="admin-empty">
                                No trainers found.
                            </td>
                        </tr>

                    <% } %>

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
