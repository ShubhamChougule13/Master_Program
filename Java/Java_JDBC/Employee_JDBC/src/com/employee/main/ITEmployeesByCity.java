
package com.employee.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.employee.connection.DBConnection;

public class ITEmployeesByCity {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();

        String query =
            "SELECT * FROM employee WHERE department = ? AND city = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, "IT");
        ps.setString(2, "Pune");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getString("name") + " - " +
                rs.getString("department") + " - " +
                rs.getString("city")
            );
        }

        rs.close();
        ps.close();
        con.close();
    }
}
