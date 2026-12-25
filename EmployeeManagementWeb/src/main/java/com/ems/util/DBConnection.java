package com.ems.util;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/employee_management";

    private static final String USERNAME = "root";

    private static final String PASSWORD = 
    		System.getenv("EMS_DB_PASSWORD");

    public static Connection getConnection() {

        Connection con = null;

        try {
        	if (PASSWORD == null || PASSWORD.isEmpty()) {
        	    throw new SQLException("Database password not configured!");
        	}
        	Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
            );

            System.out.println("Database connected successfully!");

        } catch (Exception e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

        }

        return con;
    }
}