package com.samarpan.jdbclearning;

import java.sql.*;

public class LaunchApp2 {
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
        String sql="UPDATE studentInfo set sage=19 where id=1";
        int rowAffected=statement.executeUpdate(sql);

        // Process the result
        if (rowAffected==0) 
            {
                System.out.println("Updation Failed");
        }
        else {
            System.out.println("Updation Successfull");
        }

        // Close the resources
        statement.close();
        connect.close();
    }
    
}
