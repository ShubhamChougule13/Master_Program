
package com.employee.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.employee.connection.DBConnection;

public class NameEndsWithA {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM employee WHERE name LIKE ?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, "%a");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getInt("eid") + " " +
                rs.getString("name")
            );
        }

        rs.close();
        ps.close();
        con.close();
    }
}
