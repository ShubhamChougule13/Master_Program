
package com.ipl.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.ipl.connection.DBConnection;

public class DemoUpdatePlayer {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Player ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Player Name:");
        String name = sc.nextLine();

        System.out.println("Enter Team Name:");
        String team = sc.nextLine();

        System.out.println("Enter Category:");
        String category = sc.nextLine();

        System.out.println("Enter Score:");
        int score = sc.nextInt();

        System.out.println("Enter Catches:");
        int catches = sc.nextInt();

        System.out.println("Enter Wickets:");
        int wickets = sc.nextInt();

        Connection con = DBConnection.getConnection();

        String query = "UPDATE player SET name = ?, team_name = ?, category = ?, score = ?, catches = ?, wickets = ? WHERE pid = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, name);
        ps.setString(2, team);
        ps.setString(3, category);
        ps.setInt(4, score);
        ps.setInt(5, catches);
        ps.setInt(6, wickets);
        ps.setInt(7, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Player Details Updated Successfully!");
        } else {
            System.out.println("Player ID Not Found!");
        }

        ps.close();
        con.close();
        sc.close();
    }
}
