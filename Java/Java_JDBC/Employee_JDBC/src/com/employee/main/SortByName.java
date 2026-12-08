
package com.employee.main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import com.employee.connection.DBConnection;

public class SortByName {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        String query = "SELECT * FROM employee ORDER BY name ASC";

        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(
                rs.getString("name") + " - " +
                rs.getString("city")
            );
        }

        rs.close();
        st.close();
        con.close();
    }
}
