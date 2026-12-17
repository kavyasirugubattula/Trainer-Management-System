
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    if (session.getAttribute("role") == null ||
        !"TRAINER".equals(session.getAttribute("role"))) {

        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String[] profileFields = {
        "trainerName",
        "email",
        "technicalSkills",
        "experience",
        "qualification"
    };

    int completedFields = 0;

    for (String field : profileFields) {
        Object value = session.getAttribute(field);

        if (value != null && !value.toString().trim().isEmpty()) {
            completedFields++;
        }
    }

    int completionPercentage =
        (completedFields * 100) / profileFields.length;
%>

<!DOCTYPE html>
<html>
<head>
    <title>Trainer Dashboard | TrainerHub</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body class="trainer-page">

    <nav class="navbar trainer-navbar">

        <h2>TrainerHub</h2>

        <div class="trainer-nav-links">

            <a class="trainer-nav-active"
               href="${pageContext.request.contextPath}/trainer/dashboard">
                Dashboard
            </a>

            <a href="${pageContext.request.contextPath}/trainer/profile">
                My Profile
            </a>

            <form action="${pageContext.request.contextPath}/logout"
                  method="post"
                  class="logout-form">

                <button type="submit" class="logout-btn">
                    Logout
                </button>

            </form>

        </div>

    </nav>


    <main class="trainer-dashboard-container">

        <!-- Welcome Section -->
        <section class="trainer-welcome-banner">

            <div>
                <span class="trainer-welcome-label">
                    TRAINER PORTAL
                </span>

                <h1>
                    Welcome, ${sessionScope.trainerName}!
                </h1>

                <p>
                    Manage your professional information from your dashboard.
                </p>
            </div>

            <div class="trainer-welcome-icon">✦</div>

        </section>


        <!-- Overview -->
        <section class="trainer-section-heading">

            <h2>Your Overview</h2>

            <p>
                Here is a quick look at your trainer information.
            </p>

        </section>


        <section class="trainer-dashboard-grid">

            <div class="trainer-info-card">

                <div class="trainer-info-icon">✧</div>

                <h3>Technical Skills</h3>

                <p>${sessionScope.technicalSkills}</p>

            </div>


            <div class="trainer-info-card">

                <div class="trainer-info-icon">◷</div>

                <h3>Experience</h3>

                <p>${sessionScope.experience} years</p>

            </div>


            <div class="trainer-info-card">

                <div class="trainer-info-icon">✓</div>

                <h3>Qualification</h3>

                <p>${sessionScope.qualification}</p>

            </div>

        </section>


        <!-- Profile Completion -->
        <section class="trainer-extra-grid">

            <div class="trainer-extra-card">

                <div class="trainer-extra-heading">
                    <div>
                        <h2>Profile Completion</h2>
                        <p>Keep your professional details up to date.</p>
                    </div>

                    <span class="completion-number">
                        <%= completionPercentage %>%
                    </span>
                </div>

                <div class="completion-track">
                    <div class="completion-fill"
                         style="width: <%= completionPercentage %>%;">
                    </div>
                </div>

                <p class="completion-message">
                    <%= completionPercentage == 100
                        ? "Your profile is complete!"
                        : "Complete your profile to keep your information updated." %>
                </p>

                <a href="${pageContext.request.contextPath}/trainer/profile"
                   class="trainer-text-link">
                    Update Profile →
                </a>

            </div>


            <!-- Account Information -->
            <div class="trainer-extra-card">

                <h2>Account Information</h2>

                <div class="trainer-account-row">
                    <span>Trainer Name</span>
                    <strong>${sessionScope.trainerName}</strong>
                </div>

                <div class="trainer-account-row">
                    <span>Email Address</span>
                    <strong>${sessionScope.email}</strong>
                </div>

                <div class="trainer-account-row">
                    <span>Account Role</span>
                    <strong>TRAINER</strong>
                </div>

                <div class="trainer-account-status">
                    <span class="status-dot"></span>
                    Account Active
                </div>

            </div>

        </section>


        <!-- Quick Actions -->
        <section class="trainer-profile-action">

            <div>
                <h2>Manage Your Profile</h2>

                <p>
                    Review or update your professional details whenever needed.
                </p>
            </div>

            <a class="trainer-primary-link"
               href="${pageContext.request.contextPath}/trainer/profile">
                View My Profile →
            </a>

        </section>


        <footer class="trainer-footer">
            © 2026 TrainerHub. All rights reserved.
        </footer>

    </main>

</body>
</html>
