
package com.ipl.main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.ipl.connection.DBConnection;

public class DemoMaximumWickets {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        String query = "SELECT * FROM player ORDER BY wickets DESC LIMIT 1";

        ResultSet rs = st.executeQuery(query);

        if (rs.next()) {

            System.out.println("Player ID: " + rs.getInt(1));
            System.out.println("Name: " + rs.getString(2));
            System.out.println("Team: " + rs.getString(3));
            System.out.println("Category: " + rs.getString(4));
            System.out.println("Score: " + rs.getInt(5));
            System.out.println("Catches: " + rs.getInt(6));
            System.out.println("Wickets: " + rs.getInt(7));

        } else {
            System.out.println("No Player Found!");
        }

        rs.close();
        st.close();
        con.close();
    }
}
