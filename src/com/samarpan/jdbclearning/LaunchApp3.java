package com.samarpan.jdbclearning;
import java.sql.*;

public class LaunchApp3 {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // Load and Register the Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish the Connection
        String url="jdbc:mysql://127.0.0.1:3306/jdbclearning";
        String user="root";
        String password="";
        Connection connect= DriverManager.getConnection(url,user,password);

        // Creating Statements
        Statement statement=connect.createStatement();

        // Execute the query
        String sql="SELECT * FROM studentInfo";
        ResultSet rs=statement.executeQuery(sql);

        // Process the result
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getString(4));
        }

        // Close the resources
        rs.close();
        statement.close();
        connect.close();
    }
}
