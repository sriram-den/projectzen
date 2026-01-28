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
 * Servlet implementation class loginController
 */
@WebServlet("/loginController")
public class loginController extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		
		String uname=request.getParameter("username");
		String pswd=request.getParameter("password");
		
		try {
			Model m=new Model();
			m.getUsername();
			m.getPassword();
			
			DAO d=new DAO();
//			d.register(m);
			int i=d.login(m);
			
			
			if(i==0 ) {
//				out.println("Login successful....!");
				RequestDispatcher rd=request.getRequestDispatcher("success.html");
				rd.forward(request, response);
				}
			
			else {
			RequestDispatcher rd=request.getRequestDispatcher("login.html");
			rd.include(request, response);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}

}
