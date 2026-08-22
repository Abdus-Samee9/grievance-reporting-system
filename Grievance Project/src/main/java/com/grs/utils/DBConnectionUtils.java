package com.grs.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnectionUtils {
	
	
	private static final String URL = "jdbc:mysql://localhost:3306/grievance_db";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	public static String DRIVER = "com.mysql.cj.jdbc.Driver";
	
	static
	{
		try {
			Class.forName(DRIVER);
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("MySql Driver not found ", e);
		}
	}

	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL,USER,PASSWORD);
	}
	
}
