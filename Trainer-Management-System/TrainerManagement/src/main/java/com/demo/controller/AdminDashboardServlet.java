
package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.service.TrainerService;
import com.demo.service.TrainerServiceImpl;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private TrainerService service;

    @Override
    public void init() {
        service = new TrainerServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {

            int totalTrainers = service.getTotalTrainers();

            request.setAttribute("totalTrainers", totalTrainers);

            request.getRequestDispatcher("/admin-dashboard.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Admin dashboard error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to load admin dashboard"
            );
        }
    }
}
