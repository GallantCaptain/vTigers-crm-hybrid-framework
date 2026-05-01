package com.vtiger.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DatabaseUtility {
	Connection connection;

	public void connectToDatabase() throws SQLException {
		/*
		 * Implement the logic to establish a connection to the database. Eg-: using
		 * JDBC: String url = "jdbc:mysql://localhost:3306/your_database"; String
		 * username = "your_username"; String password = "your_password"; connection =
		 * DriverManager.getConnection(url, username, password);
		 */
		Driver driverReference = new Driver();
		DriverManager.registerDriver(driverReference);
		// Replace 'localhost', 'root', & 'root' with the database URL, username, & password respectively
		connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/vtigerdb", "root", "root");
	}

	public void closeDatabaseConnection() throws SQLException {
		/*
		 * Implement the logic to close the database connection. Eg-: if (connection !=
		 * null) { connection.close(); }
		 */
		if (connection != null) {
			connection.close();
		}
	}

	public ResultSet executeQuery(String query) throws SQLException {
		/*
		 * Implement the logic to execute a query and return the result set.
		 */
		Statement statement = connection.createStatement();
		return statement.executeQuery(query);
	}
}
