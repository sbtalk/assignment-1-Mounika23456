package org.example.Question2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JdbcInsert {
    public static void main(String[] args) {
        String insertsql="insert into student(id,name,marks) values (?,?,?)";
        try(
                Connection conn= DriverManager.getConnection("jdbc:mariadb://localhost:3307/testmounika","root","root");
                PreparedStatement pst=conn.prepareStatement(insertsql);

                ) {
            pst.setInt(1,101);
            pst.setString(2,"mounika");
            pst.setDouble(3,100);
            pst.addBatch();
            pst.setInt(1,102);
            pst.setString(2,"rani");
            pst.setDouble(3,95);
            pst.addBatch();
            pst.setInt(1,103);
            pst.setString(2,"ram");
            pst.setDouble(3,65);
            pst.addBatch();
            pst.setInt(1,104);
            pst.setString(2,"mouni");
            pst.setDouble(3,98);
            pst.addBatch();
            pst.setInt(1,105);
            pst.setString(2,"govind");
            pst.setDouble(3,40);
            pst.addBatch();
            conn.setAutoCommit(false);
            try{
                pst.executeBatch();
                conn.commit();
            }
            catch(SQLException e){
                conn.rollback();
                conn.setAutoCommit(true);
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
