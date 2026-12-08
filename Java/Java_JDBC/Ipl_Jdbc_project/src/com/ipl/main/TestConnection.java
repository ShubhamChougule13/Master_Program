
package com.ipl.main;

import java.sql.Connection;

import com.ipl.connection.DBConnection;

public class TestConnection {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("Database Connected Successfully!");
        }

        con.close();
    }
}
