

<%@ page contentType="text/html;charset=UTF-8" language="java" %>

\<!DOCTYPE html>

\<html>
\<head>
&#x20;   \<title>Trainer Registration | TrainerHub\</title>
&#x20;   \<meta charset="UTF-8">
&#x20;   \<meta name="viewport" content="width=device-width, initial-scale=1.0">

```
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
```

\</head>

\<body class="auth-page register-page">

```
<div class="auth-container">

    <div class="auth-card register-card">

        <div class="auth-brand">
            <div class="auth-brand-icon">T</div>
            <span>TrainerHub</span>
        </div>

        <h1>Create Account</h1>
        <p class="subtitle">Register to access your trainer portal.</p>

        <% if (request.getAttribute("error") != null) { %>
            <p class="error">
                <%= request.getAttribute("error") %>
            </p>
        <% } %>

        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <div class="auth-form-grid">

                <div class="auth-field">
                    <label>Trainer Name</label>
                    <input type="text"
                           name="trainerName"
                           placeholder="Enter your full name"
                           required>
                </div>

                <div class="auth-field">
                    <label>Email Address</label>
                    <input type="email"
                           name="email"
                           placeholder="Enter your email"
                           required>
                </div>

                <div class="auth-field">
                    <label>Technical Skills</label>
                    <input type="text"
                           name="technicalSkills"
                           placeholder="Example: Java, SQL"
                           required>
                </div>

                <div class="auth-field">
                    <label>Experience (Years)</label>
                    <input type="number"
                           name="experience"
                           min="0"
                           placeholder="Enter experience"
                           required>
                </div>

                <div class="auth-field">
                    <label>Contact Number</label>
                    <input type="tel"
                           name="contactNumber"
                           placeholder="Enter contact number"
                           required>
                </div>

                <div class="auth-field">
                    <label>Qualification</label>
                    <input type="text"
                           name="qualification"
                           placeholder="Enter qualification"
                           required>
                </div>

                <div class="auth-field auth-full-width">
                    <label>Password</label>
                    <input type="password"
                           name="password"
                           placeholder="Create a password"
                           required>
                </div>

            </div>

            <button type="submit">Create Account</button>

        </form>

        <p class="auth-link">
            Already registered?
            <a href="${pageContext.request.contextPath}/login.jsp">
                Login here
            </a>
        </p>

    </div>

    <p class="auth-footer">© 2026 TrainerHub. All rights reserved.</p>

</div>
```

\</body> \</html>
