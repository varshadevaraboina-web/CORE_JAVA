package com.jdbc_connection.connection;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;

public class Connection {

	
       public static Connection con=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "root");
		}
		catch(Exception e){
			System.out.println(e);
		}
		return con;
}
}
