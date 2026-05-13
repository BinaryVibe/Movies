/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionManager {

    static String url = "jdbc:mysql://localhost:3306/cinema_manag";
    static String Username = "root";
    static String Password = "4990636";
    private static Connection conn;

    public static void setConnection() {
        conn = null;
        try {
            conn = DriverManager.getConnection(url, Username, Password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static Connection getConnection() {
        if (conn == null) {
            System.out.println("Connection is null");
        }
        return conn;
    }
    
}
