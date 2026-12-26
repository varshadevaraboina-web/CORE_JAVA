package com.jdbc_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBC_Connection {

	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "root");
			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");
			ps.setInt(1, 101);
			ps.setString(2, "varsha");
			ps.setInt(3, 100);
			int n = ps.executeUpdate();

		}

		catch (Exception e) {
			System.out.println(e);
		}
	}
}
