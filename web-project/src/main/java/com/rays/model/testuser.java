package com.rays.model;

import java.sql.SQLException;

import com.rays.bean.UserBean;

public class testuser {
	public static void main(String[] args) throws SQLException {
		testadd();
	}

	
	private static void testadd() throws SQLException {
		UserBean b = new UserBean();
		UserModel m = new UserModel();
		
		
		b.setFirstName("babllu");
		b.setLastName("badmash");
		b.setLogin("babllu@gmail.com");
		b.setPassword("babllu");
		m.add(b);
		System.out.println("doner");
		
		
		

	}

}
