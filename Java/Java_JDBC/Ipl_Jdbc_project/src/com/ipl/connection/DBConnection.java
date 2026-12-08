package com.ipl.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/ipl_db?createIfDatabaseNotExist";
        String username = "root";
        String pass = "root";

        Connection con = DriverManager.getConnection(url, username, pass);

        return con;
    }
}