package com.ty.lms.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	private static final String url = "jdbc:postgresql://localhost:5432/lms_db";
	private static final String user = "postgres";
	private static final String password = "root";

	public static Connection getConnection() {

		try {
			Class.forName("org.postgresql.Driver");
			return DriverManager.getConnection(url, user, password);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}