/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author talha
 */
public class AboutFrame extends JFrame {

    public AboutFrame() {
        setTitle("About Us");

        setSize(900, 900);
        setLayout(null);

        JLabel welcomeText = new JLabel("Welcome to CinemaWorld :)");
        JLabel missionText = new JLabel("Where we deliver low-resolution movies");
        JLabel missionText2 = new JLabel("At prices lower than your GPA - Quite RARE, RIGHT!!!!");
        JLabel addressText = new JLabel("Contact Information:");
        JLabel address = new JLabel("Address: 224 Park Drive, Gotham City");
        JLabel phone = new JLabel("Phone: 080080800");
        JLabel email = new JLabel("Email: notBatman@gmail.com");

        // Project members label
        JLabel membersText = new JLabel("Project Members:");
        JLabel member1 = new JLabel("- Muhammad Talha Aamir (FA23-BCS-002)");
        JLabel member2 = new JLabel("- Ashir Bin Hamid (FA23-BCS-013)");
        JLabel member3 = new JLabel("- Faraz Ahmed (FA23-BCS-020) ");

        // Set font styles
        welcomeText.setFont(new Font("Playfair", Font.BOLD, 30));
        missionText.setFont(new Font("Arial", Font.PLAIN, 20));
        missionText2.setFont(new Font("Arial", Font.PLAIN, 20));
        addressText.setFont(new Font("Arial", Font.PLAIN, 20));
        address.setFont(new Font("Arial", Font.PLAIN, 20));
        phone.setFont(new Font("Arial", Font.PLAIN, 20));
        email.setFont(new Font("Arial", Font.PLAIN, 20));
        membersText.setFont(new Font("Arial", Font.BOLD, 20));
        member1.setFont(new Font("Arial", Font.PLAIN, 18));
        member2.setFont(new Font("Arial", Font.PLAIN, 18));
        member3.setFont(new Font("Arial", Font.PLAIN, 18));

        // Set bounds for labels
        welcomeText.setBounds(260, 30, 900, 30);
        missionText.setBounds(50, 90, 900, 30);
        missionText2.setBounds(50, 110, 900, 30);
        addressText.setBounds(50, 250, 900, 30);
        address.setBounds(50, 290, 900, 30);
        phone.setBounds(50, 330, 900, 30);
        email.setBounds(50, 370, 900, 30);

        membersText.setBounds(50, 650, 400, 30);
        member1.setBounds(50, 680, 400, 30);
        member2.setBounds(50, 710, 400, 30);
        member3.setBounds(50, 740, 400, 30);

        ImageIcon imageIcon = new ImageIcon("src\\img\\About.jpg");
        int newWidth = 400;
        int newHeight = 600;
        Image img = imageIcon.getImage().getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
        imageIcon = new ImageIcon(img);
        JLabel imageLabel = new JLabel(imageIcon);
        imageLabel.setBounds(500, 200, newWidth, newHeight);

        setResizable(false);
        setUndecorated(false);
        add(imageLabel);
        add(welcomeText);
        add(missionText);
        add(missionText2);
        add(addressText);
        add(address);
        add(phone);
        add(email);
        add(membersText);
        add(member1);
        add(member2);
        add(member3);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
