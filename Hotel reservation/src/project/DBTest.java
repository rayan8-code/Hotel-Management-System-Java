/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.sql.Connection;

public class DBTest {
    public static void main(String[] args) {
        try {
            Connection con = ConnectionProvider.getConnection();
            if (con != null) {
                System.out.println("✅ Connected to Access DB successfully.");
                con.close();
            } else {
                System.out.println("❌ Connection failed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}