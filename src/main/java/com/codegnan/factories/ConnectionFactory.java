package com.codegnan.factories;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;

	public class ConnectionFactory {
	    private static final String url="jdbc:mysql://localhost:3306/car_garage_management";
	    private static final String username="root";
	    private static final String password="root";

	    public static Connection getConnection()
	            throws SQLException, ClassNotFoundException {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        return DriverManager.getConnection(url, username, password);
	    }
	}

