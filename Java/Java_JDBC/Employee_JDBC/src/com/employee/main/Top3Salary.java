
package com.employee.main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import com.employee.connection.DBConnection;

public class Top3Salary {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        String query =
            "SELECT * FROM employee ORDER BY salary DESC LIMIT 3";

        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(
                rs.getString("name") + " - " +
                rs.getDouble("salary")
            );
        }

        rs.close();
        st.close();
        con.close();
    }
}
