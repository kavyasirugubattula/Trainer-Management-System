
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login | Trainer Management System</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body class="auth-page">

    <div class="auth-container">

        <div class="auth-card">

            <div class="auth-brand">
                <div class="auth-brand-icon">T</div>
                <span>TrainerHub</span>
            </div>

            <h1>Welcome Back!</h1>
            <p class="subtitle">Sign in to continue to your trainer portal.</p>

            <% if (request.getAttribute("error") != null) { %>
                <p class="error">
                    <%= request.getAttribute("error") %>
                </p>
            <% } %>

            <% if ("1".equals(request.getParameter("registered"))) { %>
                <p class="success">
                    Registration successful! Please log in.
                </p>
            <% } %>

            <form action="${pageContext.request.contextPath}/login"
                  method="post">

                <label>Email Address</label>
                <input type="email"
                       name="email"
                       placeholder="Enter your email"
                       required>

                <label>Password</label>
                <input type="password"
                       name="password"
                       placeholder="Enter your password"
                       required>

                <button type="submit">Login to Account</button>

            </form>

            <p class="auth-link">
                New trainer?
                <a href="${pageContext.request.contextPath}/register.jsp">
                    Create an account
                </a>
            </p>

        </div>

        <p class="auth-footer">© 2026 TrainerHub. All rights reserved.</p>

    </div>

</body>
</html>
