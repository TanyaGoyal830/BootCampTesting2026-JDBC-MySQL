package com.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class studentTable {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER = "root";
	static final String PASS = "cfg1234";
	static final String QUERY = "select stu_code, name, dept_code, fine from stu_detl";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(QUERY);) {
			while (rs.next()) {
				System.out.print("stu_code:" + rs.getString("stu_code"));
				System.out.print("tit:" + rs.getString("name"));
				System.out.print("Bno:" + rs.getString("dept_code"));
				System.out.println("Bno:" + rs.getString("fine"));
			}
		}catch (Exception e) {
			e.printStackTrace();
		}

	}

}
