package com.samarpan.jdbclearning;
import java.sql.*;

public class LaunchApp6 {
    public static void main(String[] args) {
        Connection connect=null;
        Statement statement=null;
        try {
            connect = JdbcUtill.getConnection();
            statement=JdbcUtill.getStatement(connect);
            String sql="INSERT  INTO studentInfo (id, sname, sage, scity) VALUES (3,'Samira',15,'Kathmandu')";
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
        } catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            try {
                JdbcUtill.closeResources(statement,connect);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }
}
