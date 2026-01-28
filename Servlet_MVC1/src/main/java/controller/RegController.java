package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.DAO;
import model.Model;

/**
 * Servlet implementation class RegController
 */
@WebServlet("/RegController")
public class RegController extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out =response.getWriter();
		
		
		String fname=request.getParameter("firstname");
		String lname	=request.getParameter("lastname");
		String uname=request.getParameter("username");
		String pswd=request.getParameter("pasword");
		String ads=request.getParameter("addess");
		String cnt=request.getParameter("contact");
		
		try {
			Model m=new Model();
			m.setFirstname(fname);
			m.setLastname(lname);
			m.setUsername(uname);
			m.setPassword(pswd);
			m.setAddress(ads);
			m.setContact(cnt);
			
			DAO d=new DAO();
//			d.register(m);
			int i=d.register(m);
			
			if(i==1) {
//				out.println("Login successful....!");
				RequestDispatcher rd=request.getRequestDispatcher("success.html");
				rd.forward(request, response);
				}
			
			else {
			RequestDispatcher rd=request.getRequestDispatcher("registration.html");
			rd.include(request, response);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
