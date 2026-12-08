package com.rays.controler;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Loginctrl")
public class Loginctrl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("this is get method");
		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		rd.forward(request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("this is post method");
		String login = request.getParameter("login");
		String password = request.getParameter("password");
		
		if(login.equals("av@gmail.com")&& password.equals("Av@123")) {
			System.out.println("login succesfull");
			request.setAttribute("succes", "login succesfull");
		}
		else {
			System.out.println("login unsuccesfull");
			request.setAttribute("error", "login unsuccesfull");
			
		}
		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		rd.forward(request, response);

	}
}
