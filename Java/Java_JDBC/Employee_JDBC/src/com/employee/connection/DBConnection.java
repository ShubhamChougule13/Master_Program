
package com.employee.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/employee_db?createIfDoesNotExist";
        String username = "root";
        String password = "root";

        Connection con = DriverManager.getConnection(
            url, username, password
        );

        return con;
    }
}
