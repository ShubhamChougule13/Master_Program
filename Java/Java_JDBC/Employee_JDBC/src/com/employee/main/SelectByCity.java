
package com.employee.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import com.employee.connection.DBConnection;

public class SelectByCity {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter City:");
        String city = sc.nextLine();

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM employee WHERE city = ?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, city);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println(
                rs.getInt("eid") + " " +
                rs.getString("name") + " " +
                rs.getString("city")
            );
        }

        if (!found) {
            System.out.println("No Employees Found!");
        }

        rs.close();
        ps.close();
        con.close();
        sc.close();
    }
}
