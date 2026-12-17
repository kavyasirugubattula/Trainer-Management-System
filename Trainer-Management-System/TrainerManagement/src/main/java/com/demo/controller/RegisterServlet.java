
package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.exception.DuplicateTrainerException;
import com.demo.exception.TrainerException;
import com.demo.model.Trainer;
import com.demo.service.TrainerService;
import com.demo.service.TrainerServiceImpl;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    TrainerService service = new TrainerServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String trainerName = req.getParameter("trainerName");
        String email = req.getParameter("email");
        String technicalSkills = req.getParameter("technicalSkills");
        String experience = req.getParameter("experience");
        String password = req.getParameter("password");
        String contactNumber = req.getParameter("contactNumber");
        String qualification = req.getParameter("qualification");

        try {

            int exp = Integer.parseInt(experience);

            Trainer trainer = new Trainer(
                trainerName,
                email,
                technicalSkills,
                exp,
                contactNumber,
                qualification,
                password
            );

            service.register(trainer);

            res.sendRedirect(req.getContextPath() + "/login.jsp?registered=1");

        } catch (NumberFormatException e) {

            req.setAttribute("error", "Experience must be a valid number");
            req.getRequestDispatcher("/register.jsp").forward(req, res);

        } catch (DuplicateTrainerException e) {

            req.setAttribute("error", "This email is already registered");
            req.getRequestDispatcher("/register.jsp").forward(req, res);

        } catch (TrainerException e) {

            getServletContext().log("Registration failed", e);
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/register.jsp").forward(req, res);
        }
    }
}
