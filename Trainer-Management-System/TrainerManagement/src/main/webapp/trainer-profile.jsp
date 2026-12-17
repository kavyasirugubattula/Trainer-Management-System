
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.demo.model.Trainer" %>

<%
    if (session.getAttribute("role") == null ||
        !"TRAINER".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Trainer trainer = (Trainer) request.getAttribute("trainer");

    if (trainer == null) {
        response.sendRedirect(request.getContextPath() + "/trainer/profile");
        return;
    }

    String trainerName = trainer.getTrainerName() == null
            ? "Trainer" : trainer.getTrainerName();

    String initials = "";
    String[] nameParts = trainerName.trim().split("\\s+");

    if (nameParts.length > 0 && !nameParts[0].isEmpty()) {
        initials += nameParts[0].substring(0, 1).toUpperCase();
    }

    if (nameParts.length > 1) {
        initials += nameParts[nameParts.length - 1]
                .substring(0, 1).toUpperCase();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Profile | TrainerHub</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body class="trainer-page">

    <!-- Navigation -->
    <nav class="navbar trainer-navbar">

        <h2>TrainerHub</h2>

        <div class="trainer-nav-links">

            <a href="${pageContext.request.contextPath}/trainer/dashboard">
                Dashboard
            </a>

            <a class="trainer-nav-active"
               href="${pageContext.request.contextPath}/trainer/profile">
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


    <main class="professional-profile-container">

        <!-- Page Heading -->
        <div class="professional-profile-heading">
            <div>
                <span class="profile-eyebrow">TRAINER ACCOUNT</span>
                <h1>My Profile</h1>
                <p>Manage your personal and professional information.</p>
            </div>

            <a href="${pageContext.request.contextPath}/trainer/dashboard"
               class="profile-back-link">
                ← Dashboard
            </a>
        </div>


        <!-- Success and Error Messages -->
        <% if (request.getParameter("updated") != null) { %>
            <div class="profile-alert profile-alert-success">
                <span>✓</span>
                Profile updated successfully!
            </div>
        <% } %>

        <% if (request.getAttribute("error") != null) { %>
            <div class="profile-alert profile-alert-error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>


        <!-- Profile Banner -->
        <section class="professional-profile-banner">

            <div class="profile-avatar">
                <%= initials %>
            </div>

            <div class="profile-banner-details">
                <span class="profile-eyebrow">TRAINER PROFILE</span>

                <h2><%= trainerName %></h2>

                <p><%= trainer.getEmail() %></p>

                <div class="profile-status">
                    <span class="profile-status-dot"></span>
                    Active Trainer
                </div>
            </div>

            <div class="profile-id-box">
                <span>TRAINER ID</span>
                <strong>#<%= trainer.getTrainerId() %></strong>
            </div>

        </section>


        <!-- Profile Form -->
        <form id="trainerProfileForm"
              action="${pageContext.request.contextPath}/trainer/profile"
              method="post">

            <!-- Personal Information -->
            <section class="professional-profile-card">

                <div class="profile-card-heading">
                    <div class="profile-heading-icon">♙</div>

                    <div>
                        <h2>Personal Information</h2>
                        <p>Your basic account and contact details.</p>
                    </div>
                </div>

                <div class="professional-profile-grid">

                    <div class="professional-profile-field">
                        <label>Trainer ID</label>
                        <input type="text"
                               value="<%= trainer.getTrainerId() %>"
                               readonly
                               class="profile-readonly">
                    </div>

                    <div class="professional-profile-field">
                        <label>Full Name</label>
                        <input type="text"
                               name="trainerName"
                               value="<%= trainer.getTrainerName() %>"
                               required
                               disabled>
                    </div>

                    <div class="professional-profile-field">
                        <label>Email Address</label>
                        <input type="email"
                               name="email"
                               value="<%= trainer.getEmail() %>"
                               required
                               disabled>
                    </div>

                    <div class="professional-profile-field">
                        <label>Contact Number</label>
                        <input type="tel"
                               name="contactNumber"
                               value="<%= trainer.getContactNumber() %>"
                               required
                               disabled>
                    </div>

                </div>
            </section>


            <!-- Professional Information -->
            <section class="professional-profile-card">

                <div class="profile-card-heading">
                    <div class="profile-heading-icon">✧</div>

                    <div>
                        <h2>Professional Information</h2>
                        <p>Your skills, experience and educational background.</p>
                    </div>
                </div>

                <div class="professional-profile-grid">

                    <div class="professional-profile-field profile-full-width">
                        <label>Technical Skills</label>
                        <input type="text"
                               name="technicalSkills"
                               value="<%= trainer.getTechnicalSkills() %>"
                               required
                               disabled>
                    </div>

                    <div class="professional-profile-field">
                        <label>Experience (Years)</label>
                        <input type="number"
                               name="experience"
                               min="0"
                               value="<%= trainer.getExperience() %>"
                               required
                               disabled>
                    </div>

                    <div class="professional-profile-field">
                        <label>Highest Qualification</label>
                        <input type="text"
                               name="qualification"
                               value="<%= trainer.getQualification() %>"
                               required
                               disabled>
                    </div>

                </div>
            </section>


            <!-- Actions -->
            <div class="professional-profile-actions">

                <button type="button"
                        id="editProfileButton"
                        class="profile-edit-button"
                        onclick="enableProfileEditing()">
                    ✎ Edit Profile
                </button>

                <div id="profileEditActions" class="profile-edit-actions"
                     style="display:none;">

                    <button type="button"
                            class="profile-cancel-button"
                            onclick="cancelProfileEditing()">
                        Cancel
                    </button>

                    <button type="submit"
                            class="profile-save-button">
                        ✓ Save Changes
                    </button>

                </div>

            </div>

        </form>


        <footer class="trainer-footer">
            © 2026 TrainerHub. All rights reserved.
        </footer>

    </main>


    <script>
        const profileForm = document.getElementById("trainerProfileForm");
        const editButton = document.getElementById("editProfileButton");
        const editActions = document.getElementById("profileEditActions");

        let originalValues = [];

        function enableProfileEditing() {

            const fields = profileForm.querySelectorAll(
                "input:not([readonly])"
            );

            originalValues = Array.from(fields).map(field => field.value);

            fields.forEach(field => {
                field.disabled = false;
            });

            editButton.style.display = "none";
            editActions.style.display = "flex";
        }

        function cancelProfileEditing() {

            const fields = profileForm.querySelectorAll(
                "input:not([readonly])"
            );

            fields.forEach((field, index) => {
                field.value = originalValues[index];
                field.disabled = true;
            });

            editButton.style.display = "inline-flex";
            editActions.style.display = "none";
        }
    </script>

</body>
</html>
