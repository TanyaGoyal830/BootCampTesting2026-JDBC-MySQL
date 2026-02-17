package com.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
 
public class JDBC_Example4 {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER="root";
	static final String PASS ="cfg1234";
	static final String QUERY= "Select CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID from CUST_NEW";
 
	public static void main(String[] args) throws SQLException {
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
				Statement stmt = conn.createStatement();
			    ResultSet rs = stmt.executeQuery(QUERY);){
		while (rs.next()) {
			System.out.println("CID: " + rs.getString("CUSTOMER_ID"));
			System.out.println("CLNAME: " + rs.getString("CUST_LAST_NAME"));
			System.out.println("DOB: " + rs.getString("DATE_OF_BIRTH"));
			System.out.println("ACCMANAGERID: " + rs.getString("ACCOUNT_MGR_ID"));
		}
	}
	
 
	}
 
}
 