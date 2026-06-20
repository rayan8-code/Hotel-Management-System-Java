/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author: 
 * Muhammad Hasan Rashid (073)
 * Muhammad Rayyan Faisal (090)
 * Ali Murtaza (065)
 * 
*/

import javax.swing.SwingUtilities;
public class HotelReservation {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Login loginForm = new Login();
            loginForm.setVisible(true);
        });
    }
}
 
