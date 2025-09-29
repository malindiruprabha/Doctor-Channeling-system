package hospital.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Logout extends JFrame implements ActionListener {
    JButton b2;

    Logout() {
        // Panel Settings
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        // Image Icon
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/logout.jpeg"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(image));
        label.setBounds(350, 150, 200, 200);
        panel.add(label);

        // Label for LOG OUT
        JLabel labelName = new JLabel("LOG OUT");
        labelName.setBounds(350, 50, 200, 50);
        labelName.setFont(new Font("Tahoma", Font.BOLD, 30));
        panel.add(labelName);

        // Cancel Button
        b2 = new JButton("Log out");
        b2.setBounds(350, 400, 120, 40); // Positioned below the image
        b2.setFont(new Font("serif", Font.BOLD, 15));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this); // Listen for clicks
        panel.add(b2);

        // Frame Settings
        setTitle("Logout Page");
        setUndecorated(true); // Removes the default window decoration
        setSize(850, 550);
        setLayout(null);
        setLocation(300, 250);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b2) {
            System.out.println("Exiting website...");
            System.exit(0); // Exit the program
        }
    }

    public static void main(String[] args) {
        new Logout();
    }
}