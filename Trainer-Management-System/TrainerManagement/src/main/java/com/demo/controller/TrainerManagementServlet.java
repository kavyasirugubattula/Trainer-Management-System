
package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.model.Trainer;
import com.demo.service.TrainerService;
import com.demo.service.TrainerServiceImpl;

@WebServlet("/admin/trainers")
public class TrainerManagementServlet extends HttpServlet {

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

            String keyword = request.getParameter("keyword");

            if (keyword != null && !keyword.trim().isEmpty()) {
                request.setAttribute("trainers",
                        service.searchTrainers(keyword.trim()));
            } else {
                request.setAttribute("trainers",
                        service.getAllTrainers());
            }

            request.getRequestDispatcher("/manage-trainers.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Fetching trainers failed", e);

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to fetch trainers");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String action = request.getParameter("action");

        try {

            if ("delete".equals(action)) {

                int trainerId = Integer.parseInt(
                        request.getParameter("trainerId"));

                service.deleteTrainer(trainerId);

            } else if ("add".equals(action)) {

                String trainerName = request.getParameter("trainerName");
                String email = request.getParameter("email");
                String technicalSkills = request.getParameter("technicalSkills");
                int experience = Integer.parseInt(request.getParameter("experience"));
                String contactNumber = request.getParameter("contactNumber");
                String qualification = request.getParameter("qualification");
                String password = request.getParameter("password");

                Trainer trainer = new Trainer(
                        trainerName,
                        email,
                        technicalSkills,
                        experience,
                        contactNumber,
                        qualification,
                        password);

                service.register(trainer);

            } else if ("update".equals(action)) {

                int trainerId = Integer.parseInt(
                        request.getParameter("trainerId"));

                Trainer trainer = service.getTrainerById(trainerId);

                trainer.setTrainerName(request.getParameter("trainerName"));
                trainer.setEmail(request.getParameter("email"));
                trainer.setTechnicalSkills(request.getParameter("technicalSkills"));
                trainer.setExperience(
                        Integer.parseInt(request.getParameter("experience")));
                trainer.setContactNumber(request.getParameter("contactNumber"));
                trainer.setQualification(request.getParameter("qualification"));

                service.updateTrainer(trainer);

            }

            response.sendRedirect(
                    request.getContextPath() + "/admin/trainers");

        } catch (Exception e) {

            getServletContext().log("Trainer management failed", e);

            request.setAttribute("error", "Unable to complete the operation.");
            doGet(request, response);
        }
    }
}
