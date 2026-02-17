package com.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_Example5 {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER="root";
	static final String PASS ="cfg1234";
	static final String QUERY= "Select GRADE,LOSAL,HISAL from SALGRADE";

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
				Statement stmt = conn.createStatement();
			    ResultSet rs = stmt.executeQuery(QUERY);){
		while (rs.next()) {
			System.out.println("grade: " + rs.getString("GRADE"));
			System.out.println("losal: " + rs.getString("LOSAL"));
			System.out.println("hisal: " + rs.getString("HISAL"));
			
		}
	}
	
 
	}
 
}
		