package com.ems_ak.controller;

import java.io.IOException;
import java.sql.ResultSet;

import com.ems_ak.model.DBServiceIMPL;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/updateReg")
public class UpdateRegistrationController extends HttpServlet{
	private static final long serialVersionUID = 1L;

	public UpdateRegistrationController() {
		super();
		
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			int id=Integer.parseInt(req.getParameter("id"));
			DBServiceIMPL service=new DBServiceIMPL();
			service.connectDB();
			ResultSet result = service.getRegistrationsById(id);
			if(result.next()) {
			req.setAttribute("id", result.getInt(1));
			req.setAttribute("name", result.getString(2));
			req.setAttribute("course", result.getString(3));
			req.setAttribute("email", result.getString(4));
			req.setAttribute("mobile", result.getString(5));
			RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/update_Registration.jsp");
			rd.forward(req, resp);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String course = req.getParameter("course");
		String email = req.getParameter("email");
		String mobile = req.getParameter("mobile");
		
		HttpSession session = req.getSession(false);
		session.setMaxInactiveInterval(10);
		if(session.getAttribute("email")!=null) {
		DBServiceIMPL service=new DBServiceIMPL();
		service.connectDB();
		int user_Id = service.getUserBYEmail((String)session.getAttribute("email"));
		String updateStatus = service.updateRegistrationData(id,name,course,email,mobile,user_Id);
		ResultSet result= service.getRegistrationsByUserId(user_Id);
		req.setAttribute("res", result);
		RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/list_registration.jsp");
		rd.forward(req, resp);
		}else {
			RequestDispatcher red = req.getRequestDispatcher("index.jsp");
			red.forward(req, resp);
		}
		
		
	}
	

}
