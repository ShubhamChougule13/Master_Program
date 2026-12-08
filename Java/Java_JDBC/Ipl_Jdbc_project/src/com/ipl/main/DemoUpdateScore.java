
package com.ipl.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.ipl.connection.DBConnection;

public class DemoUpdateScore {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Player ID:");
        int id = sc.nextInt();

        System.out.println("Enter New Score:");
        int score = sc.nextInt();

        Connection con = DBConnection.getConnection();

        String query = "UPDATE player SET score = ? WHERE pid = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, score);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Player Score Updated Successfully!");
        } else {
            System.out.println("Player ID Not Found!");
        }

        ps.close();
        con.close();
        sc.close();
    }
}
