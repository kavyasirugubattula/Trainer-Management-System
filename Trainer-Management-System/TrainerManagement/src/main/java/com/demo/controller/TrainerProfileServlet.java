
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

@WebServlet("/trainer/profile")
public class TrainerProfileServlet extends HttpServlet {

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

        if (session == null || !"TRAINER".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            int trainerId = (Integer) session.getAttribute("trainerId");

            Trainer trainer = service.getTrainerById(trainerId);

            request.setAttribute("trainer", trainer);

            request.getRequestDispatcher("/trainer-profile.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            getServletContext().log("Unable to load trainer profile", e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load trainer profile");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || !"TRAINER".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            int trainerId = (Integer) session.getAttribute("trainerId");

            Trainer trainer = service.getTrainerById(trainerId);

            trainer.setTrainerName(request.getParameter("trainerName"));
            trainer.setEmail(request.getParameter("email"));
            trainer.setTechnicalSkills(request.getParameter("technicalSkills"));
            trainer.setExperience(Integer.parseInt(request.getParameter("experience")));
            trainer.setContactNumber(request.getParameter("contactNumber"));
            trainer.setQualification(request.getParameter("qualification"));

            service.updateTrainer(trainer);

            session.setAttribute("trainerName", trainer.getTrainerName());
            session.setAttribute("email", trainer.getEmail());
            session.setAttribute("technicalSkills", trainer.getTechnicalSkills());
            session.setAttribute("experience", trainer.getExperience());
            session.setAttribute("qualification", trainer.getQualification());

            response.sendRedirect(request.getContextPath() + "/trainer/profile?updated=1");

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Experience must be a valid number");
            doGet(request, response);

        } catch (Exception e) {
            getServletContext().log("Unable to update trainer profile", e);
            request.setAttribute("error", "Unable to update profile");
            doGet(request, response);
        }
    }
}
