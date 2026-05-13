/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testgui;

import GUI.Admin.MovieTheaters;
import db.DBConnectionManager;
import javax.swing.JFrame;

/**
 *
 * @author talha
 */
public class TestMovieTheaters {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DBConnectionManager.setConnection();
        MovieTheaters screen = new MovieTheaters();
        screen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        screen.setVisible(true);
    }
    
}
