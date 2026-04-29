package com.flight;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        Class.forName("org.postgresql.Driver");

        String url = "jdbc:postgresql://ep-twilight-truth-am80d4nk.c-5.us-east-1.aws.neon.tech:5432/neondb?sslmode=require";
        String user = "neondb_owner";
        String password = "npg_9tYKlC3oZxqy";

        return DriverManager.getConnection(url, user, password);
    }
}