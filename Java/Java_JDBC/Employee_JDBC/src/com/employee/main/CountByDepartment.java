
package com.employee.main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import com.employee.connection.DBConnection;

public class CountByDepartment {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        String query =
            "SELECT department, COUNT(*) AS total " +
            "FROM employee GROUP BY department";

        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(
                "Department: " + rs.getString("department")
            );

            System.out.println(
                "Total Employees: " + rs.getInt("total")
            );

            System.out.println("--------------------");
        }

        rs.close();
        st.close();
        con.close();
    }
}
