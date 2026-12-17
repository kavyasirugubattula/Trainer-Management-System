package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.exception.InvalidCredentialsException;
import com.demo.exception.TrainerException;
import com.demo.model.Trainer;
import com.demo.service.TrainerService;
import com.demo.service.TrainerServiceImpl;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private TrainerService service;

    @Override
    public void init() {
    	service = new TrainerServiceImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
    	request.setCharacterEncoding("UTF-8");

    	String email=request.getParameter("email");
    	String password = request.getParameter("password");

    	try {
    		Trainer trainer = service.login(email, password);
    		HttpSession oldSession = request.getSession(false);

    		if(oldSession != null) {
    			oldSession.invalidate();
    		}

    		HttpSession session = request.getSession(true);

    		session.setAttribute("trainerId", trainer.getTrainerId());
    		session.setAttribute("trainerName", trainer.getTrainerName());
    		session.setAttribute("email", trainer.getEmail());
    		session.setAttribute("technicalSkills", trainer.getTechnicalSkills());
    		session.setAttribute("experience", trainer.getExperience());
    		session.setAttribute("qualification", trainer.getQualification());
    		session.setAttribute("role", trainer.getRole());

    		session.setMaxInactiveInterval(20 * 60);

    		if ("ADMIN".equals(trainer.getRole())) {
    		    response.sendRedirect(request.getContextPath() + "/admin/dashboard");
    		}
    		else if ("TRAINER".equals(trainer.getRole())) {
    		    response.sendRedirect(request.getContextPath() + "/trainer/dashboard");
    		}
    		else {
    		    session.invalidate();
    		    response.sendRedirect(request.getContextPath() + "/login.jsp");
    		}
    	}
    	catch(InvalidCredentialsException e) {
    		request.setAttribute("error", "Invalid email or password");
    		request.getRequestDispatcher("/login.jsp").forward(request, response);
    	}
    	catch(TrainerException e) {
    		getServletContext().log("Login error",e);
    		request.setAttribute("error", "Unable to login. Please try again.");
    		request.getRequestDispatcher("/login.jsp").forward(request, response);
    	}
    }
}