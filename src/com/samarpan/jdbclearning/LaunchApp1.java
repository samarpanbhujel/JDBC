package com.samarpan.jdbclearning;
import java.sql.*;

public class LaunchApp1{


    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // Load and Register the Driver
        Class.forName("com.mysql.cj.jdbc.Driver");// Runs the static block of Driver class 
                                                  // The static block contains 
                                                  // DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

        // Establish the Connection
        String url="jdbc:mysql://127.0.0.1:3306/jdbclearning";
        String user="root";
        String password="";
        Connection connect =DriverManager.getConnection(url,user,password);

        // Creating Statement
        Statement statement=connect.createStatement();

        // Execute querry

        // Process the result
        
        // Close the resources
        statement.close();
        connect.close();

    }
}