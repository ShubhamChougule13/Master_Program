
package com.employee.main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import com.employee.connection.DBConnection;

public class SelectAll {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        String query = "SELECT * FROM employee";

        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("eid"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Designation: " + rs.getString("designation"));
            System.out.println("Salary: " + rs.getDouble("salary"));
            System.out.println("City: " + rs.getString("city"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("------------------------");
        }

        rs.close();
        st.close();
        con.close();
    }
}
