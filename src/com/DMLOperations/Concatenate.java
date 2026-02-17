package com.DMLOperations;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class Concatenate {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER="root";
	static final String PASS ="cfg1234";

	public static void main(String[] args) throws SQLException {
		// 1. Create Connection
		Connection con = DriverManager.getConnection(DB_URL, USER, PASS);
		// 2. Create Statement / Query
		Statement stmt = con.createStatement();

		String q10 = "select concat(ename,job) as emp_concat from emp where deptno = 10";
		String q20 = "select concat(ename,job) as emp_concat from emp where deptno = 20";
		String q30 = "select concat(ename,job) as emp_concat from emp where deptno = 30";

		
		ResultSet rs = stmt.executeQuery(q10);
		System.out.println("===================================");
		while (rs.next()) {
			System.out.println(rs.getString("emp_concat"));
		}
		rs.close();

		// Execute and print results for dept 20
		rs = stmt.executeQuery(q20);
		System.out.println("===================================");
		while (rs.next()) {
			System.out.println(rs.getString("emp_concat"));
		}
		rs.close();

		rs = stmt.executeQuery(q30);
		System.out.println("===================================");
		while (rs.next()) {
			System.out.println(rs.getString("emp_concat"));
		}
		rs.close();

		stmt.close();
		con.close();
		System.out.println("Statement Executed : Inserted Values Successfully");
	}
}