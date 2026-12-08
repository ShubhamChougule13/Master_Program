
package com.employee.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import com.employee.connection.DBConnection;

public class SalaryBetween {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Minimum Salary:");
        double min = sc.nextDouble();

        System.out.println("Enter Maximum Salary:");
        double max = sc.nextDouble();

        Connection con = DBConnection.getConnection();

        String query =
            "SELECT * FROM employee WHERE salary BETWEEN ? AND ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, min);
        ps.setDouble(2, max);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getString("name") + " - " +
                rs.getDouble("salary")
            );
        }

        rs.close();
        ps.close();
        con.close();
        sc.close();
    }
}
