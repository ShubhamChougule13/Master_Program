
package com.ipl.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.ipl.connection.DBConnection;

public class DemoDeletePlayer {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Player ID to Delete:");
        int id = sc.nextInt();

        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM player WHERE pid = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Player Deleted Successfully!");
        } else {
            System.out.println("Player ID Not Found!");
        }

        ps.close();
        con.close();
        sc.close();
    }
}
