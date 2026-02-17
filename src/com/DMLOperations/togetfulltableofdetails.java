package com.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class togetfulltableofdetails {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/AutomationTesting";
	static final String USER="root";
	static final String PASS ="cfg1234";
	static final String QUERY= "Select fname,lname,email,phone_no,company from details";
 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(QUERY);) {
			while (rs.next()) {
				System.out.print("fname:" + rs.getString("fname"));
				System.out.print("lname:" + rs.getString("lname"));
				System.out.print("email:" + rs.getString("email"));
				System.out.println("phone_no:" + rs.getString("phone_no"));
				System.out.println("company:" + rs.getString("company"));
			}
		}catch (Exception e) {
			e.printStackTrace();

	}

	}
}
