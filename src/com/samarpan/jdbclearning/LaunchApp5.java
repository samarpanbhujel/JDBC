package com.samarpan.jdbclearning;

import java.sql.*;


public class LaunchApp5 {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url="jdbc:mysql://127.0.0.1:3306/jdbclearning";
        String user="root";
        String password="";
        Connection connect=DriverManager.getConnection(url,user,password);

        Statement statement=connect.createStatement();

        String sql="INSERT  INTO studentInfo (id, sname, sage, scity) VALUES (2,'Ram',40,'Chitwan')";
        boolean status=statement.execute(sql);

        if (status) {
            System.out.println("Select Querry");
            ResultSet rs= statement.getResultSet();
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getString(4));
            }
        }
        else {
            System.out.println("Non Select Querry");
            int rowAffected= statement.getUpdateCount();
            if (rowAffected==0) {
                System.out.println("Operation failed");
            }
            else {
                System.out.println("Operation Successfull");
            }
        }
        statement.close();
        connect.close();
        

    }
}
