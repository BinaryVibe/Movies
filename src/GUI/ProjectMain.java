/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package GUI;

import db.DBConnectionManager;

/**
 *
 * @author talha
 */
public class ProjectMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        DBConnectionManager.setConnection();

        MainPg main = new MainPg();

        main.setResizable(false);
        main.setLocationRelativeTo(null);
        main.setVisible(true);

    }

}
