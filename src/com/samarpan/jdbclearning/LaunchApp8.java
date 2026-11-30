package com.samarpan.jdbclearning;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LaunchApp8 {
    public static void main(String[] args) {
        Connection connect=null;
        PreparedStatement pStatement =null;
        try {
            connect=JdbcUtill.getConnection();
            
            String sql="INSERT INTO studentInfo(id,sname,sage,scity) VALUES (?,?,?,?)";
            pStatement=connect.prepareStatement(sql);

            pStatement.setInt(1, 5);
            pStatement.setString(2, "Krisha");
            pStatement.setInt(3, 18);
            pStatement.setString(4, "Bharatpur");

            pStatement.addBatch();

            pStatement.setInt(1, 6);
            pStatement.setString(2, "Alisha");
            pStatement.setInt(3, 18);
            pStatement.setString(4, "Kathmandu");

            pStatement.addBatch();

            pStatement.setInt(1, 7);
            pStatement.setString(2, "Delisha");
            pStatement.setInt(3, 18);
            pStatement.setString(4, "Chitwan");

            pStatement.addBatch();

            

            int rows[]=pStatement.executeBatch();
            System.out.println("Successfully executed: " + rows.length + " batches");
            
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
