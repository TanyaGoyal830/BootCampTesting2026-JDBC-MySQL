package com.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class OrderByDeptNo {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER="root";
	static final String PASS ="cfg1234";
	static final String QUERY= "SELECT deptno FROM EMP ORDER BY deptno";

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
				Statement stmt = conn.createStatement();
			    ResultSet rs = stmt.executeQuery(QUERY);){
		while (rs.next()) {
			System.out.println("orderby deptno: " + rs.getString("deptno"));
			
			
		}
	}

	}

}
