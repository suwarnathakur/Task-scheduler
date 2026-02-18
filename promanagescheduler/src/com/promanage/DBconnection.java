package com.promanage;

import java.sql.Connection;
import java.sql.DriverManager;


public class DBconnection {
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:62066/promanage_db",
                "postgres",
                "mummapapa"
        );
    }
}

