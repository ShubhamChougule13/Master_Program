
package com.employee.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import com.employee.connection.DBConnection;

public class SalaryGreaterThan {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Minimum Salary:");
        double salary = sc.nextDouble();

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM employee WHERE salary > ?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setDouble(1, salary);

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
