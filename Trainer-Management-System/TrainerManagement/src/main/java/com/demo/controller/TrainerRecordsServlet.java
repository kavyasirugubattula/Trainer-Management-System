
package com.demo.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.model.Trainer;
import com.demo.service.TrainerService;
import com.demo.service.TrainerServiceImpl;

public class TrainerRecordsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private TrainerService service;

    @Override
    public void init() throws ServletException {
        service = new TrainerServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !"ADMIN".equals(session.getAttribute("role"))) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            String keyword = request.getParameter("keyword");

            List<Trainer> trainers;

            if (keyword != null && !keyword.trim().isEmpty()) {
                trainers = service.searchTrainers(keyword.trim());
            } else {
                trainers = service.getAllTrainers();
            }

            request.setAttribute("trainers", trainers);
            request.setAttribute("keyword", keyword);

            request.getRequestDispatcher("/trainer-records.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            getServletContext().log(
                    "Error loading trainer records", e);

            throw new ServletException(
                    "Unable to load trainer records", e);
        }
    }
}
