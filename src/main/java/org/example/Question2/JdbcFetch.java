package org.example.Question2;

import java.sql.*;

public class JdbcFetch {
    public static void main(String[] args) throws SQLException {
        Connection conn = DriverManager.getConnection("jdbc:mariadb://localhost:3307/testmounika","root","root");
        PreparedStatement pst=conn.prepareStatement("select * from student");
        ResultSet rs=pst.executeQuery();
        while(rs.next()){
            System.out.println(rs.getInt("id")+" "+rs.getString("name")+" "+rs.getDouble("marks"));
        }
    }
}
