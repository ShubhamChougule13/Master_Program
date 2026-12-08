
package com.employee.main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import com.employee.connection.DBConnection;

public class AverageSalary {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        String query = "SELECT AVG(salary) AS average_salary FROM employee";

        ResultSet rs = st.executeQuery(query);

        if (rs.next()) {
            System.out.println(
                "Average Salary: " + rs.getDouble("average_salary")
            );
        }

        rs.close();
        st.close();
        con.close();
    }
}
