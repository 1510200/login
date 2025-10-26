package com.ems_ak.controller;

import java.io.IOException;

import com.ems_ak.model.DBServiceIMPL;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/verifyLogin")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LoginController() {
		
		
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			String email=req.getParameter("email");
			String password = req.getParameter("password");
			DBServiceIMPL service=new DBServiceIMPL();
			service.connectDB();
			boolean status = service.VerifyLogin(email, password);
			if(status) {
				HttpSession session = req.getSession(true);
				session.setMaxInactiveInterval(10);
				session.setAttribute("email",email);
				RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/registration.jsp");
				rd.forward(req, resp);
			}else {
				//Error Message
				req.setAttribute("error", "Invalid email/password");
				RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
				rd.forward(req, resp);
			}
		} catch (Exception e) {
			RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
			rd.forward(req, resp);
		}
	}
	

}
