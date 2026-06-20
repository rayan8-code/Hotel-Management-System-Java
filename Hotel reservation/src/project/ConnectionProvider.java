/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvider {
     public static Connection getConnection() {
        try {
            String path = "C:\\Users\\Administrator\\Documents\\hotel_management.accdb";
            Connection con = DriverManager.getConnection("jdbc:ucanaccess://" + path);
            return con;
        } catch (SQLException e) {
            return null;
        }
    }
}