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

@WebServlet("/savereg")
public class RegistrationController extends HttpServlet{
	private static final long serialVersionUID = 1L;
	

	public RegistrationController() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher rd= req.getRequestDispatcher("/WEB-INF/views/registration.jsp");
		rd.forward(req, resp);
		
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String course = req.getParameter("course");
		String email = req.getParameter("email");
		String mobile = req.getParameter("mobile");
		
		HttpSession session = req.getSession(false);
		session.setMaxInactiveInterval(10);
//		System.out.println(session.getAttribute("email"));
		if(session.getAttribute("email")!=null) {
		DBServiceIMPL service=new DBServiceIMPL();
		service.connectDB();
		int userId = service.getUserBYEmail((String)session.getAttribute("email"));
		//save registration
		service.saveRegistration(name,course,email,mobile,userId);
		}else {
			req.setAttribute("error", "session close login again");
			RequestDispatcher red = req.getRequestDispatcher("index.jsp");
			red.forward(req, resp);
		}
	
	}
	
}
