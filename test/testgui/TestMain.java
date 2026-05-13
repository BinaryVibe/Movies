/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testgui;

import GUI.AvailableMovies;
import db.DBConnectionManager;

/**
 *
 * @author talha
 */
public class TestMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DBConnectionManager.setConnection();
        AvailableMovies test = new AvailableMovies();
        test.setVisible(true);
        test.setLocationRelativeTo(null);
    }
    
}
