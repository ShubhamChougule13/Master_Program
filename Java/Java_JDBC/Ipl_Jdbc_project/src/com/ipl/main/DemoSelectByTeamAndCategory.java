
package com.ipl.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.ipl.connection.DBConnection;

public class DemoSelectByTeamAndCategory {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Team Name:");
        String team = sc.nextLine();

        System.out.println("Enter Category:");
        String category = sc.nextLine();

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM player WHERE team_name = ? AND category = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, team);
        ps.setString(2, category);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("Player ID: " + rs.getInt(1));
            System.out.println("Name: " + rs.getString(2));
            System.out.println("Team: " + rs.getString(3));
            System.out.println("Category: " + rs.getString(4));
            System.out.println("Score: " + rs.getInt(5));
            System.out.println("Catches: " + rs.getInt(6));
            System.out.println("Wickets: " + rs.getInt(7));

            System.out.println("-------------------------");
        }

        if (!found) {
            System.out.println("No Players Found!");
        }

        rs.close();
        ps.close();
        con.close();
        sc.close();
    }
}
