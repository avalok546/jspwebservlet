package com.rays.controler;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Registerctrl")
public class Registerctrl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("thios is get mthod");
		RequestDispatcher rd = request.getRequestDispatcher("RegisterView.jsp");
		rd.forward(request, resp);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("thios is post method");
		String name = request.getParameter("firstName");
		String lastname = request.getParameter("lastName");
		String login = request.getParameter("login");
		String password = request.getParameter("password");
		String dob = request.getParameter("dob");
		String gender = request.getParameter("gender");

		System.out.println(name);
		System.out.println(lastname);
		System.out.println(login);
		System.out.println(password);
		System.out.println(gender);
		request.setAttribute("succes", "registration succesfully");

		RequestDispatcher rd = request.getRequestDispatcher("RegisterView.jsp");
		rd.forward(request, resp);

	}
}
