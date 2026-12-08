
package com.ipl.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.ipl.connection.DBConnection;

public class DemoSelectById {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Player ID:");
        int id = sc.nextInt();

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM player WHERE pid = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("Player ID: " + rs.getInt(1));
            System.out.println("Name: " + rs.getString(2));
            System.out.println("Team: " + rs.getString(3));
            System.out.println("Category: " + rs.getString(4));
            System.out.println("Score: " + rs.getInt(5));
            System.out.println("Catches: " + rs.getInt(6));
            System.out.println("Wickets: " + rs.getInt(7));

        } else {

            System.out.println("Player Not Found!");
        }

        con.close();
        ps.close();
        sc.close();
    }
}
