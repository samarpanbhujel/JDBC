package com.samarpan.jdbclearning;
import java.sql.*;
import java.util.Scanner;

public class LaunchApp7 {
    public static void main(String[] args) {
        Connection connect=null;
        PreparedStatement pStatement =null;
        try {
            connect=JdbcUtill.getConnection();
            
            String sql="INSERT INTO studentInfo(id,sname,sage,scity) VALUES (?,?,?,?)";
            pStatement=connect.prepareStatement(sql);

            Scanner sc=new Scanner(System.in);

            System.out.println("Please Enter The Data Carefully");
            System.out.println("Enter id: ");
            int id = sc.nextInt();
            pStatement.setInt(1, id);;

            System.out.println("Enter name: ");
            String Sname = sc.next();
            pStatement.setString(2, Sname);

            System.out.println("Enter age: ");
            int age = sc.nextInt();
            pStatement.setInt(3, age);

            System.out.println("Enter city: ");
            String city = sc.next();
            pStatement.setString(4, city);

            pStatement.execute();
            sc.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            try {
                JdbcUtill.closeResources(pStatement, connect);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }
    
}
