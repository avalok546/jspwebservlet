
package com.rays.controler;

import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Registerctrl")
public class Registerctrl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher rd = request.getRequestDispatcher("RegisterView.jsp");

		rd.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		UserBean bean = new UserBean();
		UserModel model = new UserModel();

		String fn = request.getParameter("firstName");
		String ln = request.getParameter("lastName");
		String login = request.getParameter("login");
		String pass = request.getParameter("password");
		String dob = request.getParameter("dob");

		try {

			bean.setFirstName(fn);
			bean.setLastName(ln);
			bean.setLogin(login);
			bean.setPassword(pass);
			bean.setDob(sdf.parse(dob));

			model.add(bean);

			request.setAttribute("succ", "User registration successfully");

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("err", e.getMessage());
			e.printStackTrace();
		}

		RequestDispatcher rd = request.getRequestDispatcher("RegisterView.jsp");

		rd.forward(request, response);
	}
}
