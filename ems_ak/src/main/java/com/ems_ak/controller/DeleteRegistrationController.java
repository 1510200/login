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
@WebServlet("/deleteReg")
public class DeleteRegistrationController extends HttpServlet{
	private static final long serialVersionUID = 1L;
	

	public DeleteRegistrationController() {
		super();
		
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      try {
  		
        int id = Integer.parseInt(req.getParameter("id"));
        DBServiceIMPL service=new DBServiceIMPL();
      	service.connectDB();
      	service.deleteRegistrationById(id);
      	HttpSession session = req.getSession(false);
      	session.setMaxInactiveInterval(10);
      	if(session.getAttribute("email")!=null) {
      	int userId = service.getUserBYEmail((String)session.getAttribute("email"));
      	ResultSet result= service.getRegistrationsByUserId(userId);
      	req.setAttribute("res", result);
      	RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/list_registration.jsp");
      	rd.forward(req, resp);
  		System.out.println(id);
      	}else {
      		RequestDispatcher red = req.getRequestDispatcher("index.jsp");
    		red.forward(req, resp);
      	}
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	}
	
	
	

}
