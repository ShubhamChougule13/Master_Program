
package com.ipl.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.ipl.connection.DBConnection;

public class DemoSelectBatsman {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM player WHERE category = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, "Batsman");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println("Player ID: " + rs.getInt(1));
            System.out.println("Name: " + rs.getString(2));
            System.out.println("Team: " + rs.getString(3));
            System.out.println("Category: " + rs.getString(4));
            System.out.println("Score: " + rs.getInt(5));
            System.out.println("Catches: " + rs.getInt(6));
            System.out.println("Wickets: " + rs.getInt(7));

            System.out.println("------------------------");
        }

        con.close();
        ps.close();
    }
}
