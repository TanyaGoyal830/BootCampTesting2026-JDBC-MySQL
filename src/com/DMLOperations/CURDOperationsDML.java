package com.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;



public class CURDOperationsDML {
	

	public static void main(String[] args) throws SQLException  {
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/AutomationTesting", "root", "cfg1234");
		Statement stmt = conn.createStatement();
		String s = 
				"INSERT INTO details VALUES " +
					    "('Anil','kumar','anil@gmail.com',89624536,'zxw')," +
					    "('Sunita','Sharma','sunita@gmail.com',98123456,'abc')," +
					    "('Rohit','Verma','rohit@gmail.com',98765432,'def')," +
					    "('Priya','Mehta','priya@gmail.com',91234567,'ghi')," +
					    "('Vikas','Singh','vikas@gmail.com',90123456,'jkl')," +
					    "('Neha','Kapoor','neha@gmail.com',90987654,'mno');";

		stmt.execute(s);
		conn.close();
		System.out.println("statment executed : inerted value successfully");
		

	}

}
