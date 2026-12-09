package com.rays.controler;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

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
		UserBean bean = new UserBean();
		UserModel model = new UserModel();
		SimpleDateFormat date = new SimpleDateFormat("yyyy-mm-dd");
		
		String login = request.getParameter("login");
		String password = request.getParameter("password");

		try {
			bean = model.authenticate(login, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(login.equals(bean.getLogin())&& password.equals(bean.getPassword())) {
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
