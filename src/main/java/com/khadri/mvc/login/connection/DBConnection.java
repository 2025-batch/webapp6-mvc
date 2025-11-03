package com.khadri.mvc.login.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	private static Connection conn;

	public static void createConnection(String driver, String url, String un, String pwd) {

		try {

			Class.forName(driver);
			conn = DriverManager.getConnection(url, un, pwd);

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public static Connection getConnection() {
		return conn;
	}
}
