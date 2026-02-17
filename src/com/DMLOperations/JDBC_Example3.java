package com.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
 
public class JDBC_Example3 {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER="root";
	static final String PASS ="cfg1234";
	static final String QUERY= "Select ORDER_ID,ORDER_DATE,ORDER_MODE,CUSTOMER_ID,ORDER_TOTAL from order_new";
 
	public static void main(String[] args) throws Exception {
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
				Statement stmt = conn.createStatement();
			    ResultSet rs = stmt.executeQuery(QUERY);){
		while (rs.next()) {
			System.out.println("OID: " + rs.getString("ORDER_ID"));
			System.out.println("ODATE: " + rs.getString("ORDER_DATE"));
			System.out.println("OMODE: " + rs.getString("ORDER_MODE"));
			System.out.println("CID: " + rs.getString("CUSTOMER_ID"));
			System.out.println("OTOTAL: " + rs.getString("ORDER_TOTAL"));
		}
	}
 
 
	}
 
}
 
