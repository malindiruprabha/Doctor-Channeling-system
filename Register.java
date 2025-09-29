package hospital.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

public class Register extends JFrame implements ActionListener {
    JTextField textFieldUserId, textFieldName, textFieldEmail, textFieldPhone;
    JPasswordField passwordField;
    JButton b1, b2;

    Register() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/register.png"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(image));
        label.setBounds(550, 150, 200, 200);
        panel.add(label);

        // Title
        JLabel labelTitle = new JLabel("USER REGISTRATION");
        labelTitle.setBounds(118, 11, 360, 53);
        labelTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(labelTitle);

        // User ID
        JLabel labelUserId = new JLabel("User ID:");
        labelUserId.setBounds(35, 100, 200, 14);
        labelUserId.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelUserId.setForeground(Color.WHITE);
        panel.add(labelUserId);

        textFieldUserId = new JTextField();
        textFieldUserId.setBounds(270, 100, 200, 20);
        panel.add(textFieldUserId);

        // Name
        JLabel labelName = new JLabel("Name:");
        labelName.setBounds(35, 150, 200, 14);
        labelName.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName.setForeground(Color.WHITE);
        panel.add(labelName);

        textFieldName = new JTextField();
        textFieldName.setBounds(270, 150, 200, 20);
        panel.add(textFieldName);

        // Email
        JLabel labelEmail = new JLabel("Email:");
        labelEmail.setBounds(35, 200, 200, 14);
        labelEmail.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelEmail.setForeground(Color.WHITE);
        panel.add(labelEmail);

        textFieldEmail = new JTextField();
        textFieldEmail.setBounds(270, 200, 200, 20);
        panel.add(textFieldEmail);

        // Phone
        JLabel labelPhone = new JLabel("Phone:");
        labelPhone.setBounds(35, 250, 200, 14);
        labelPhone.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelPhone.setForeground(Color.WHITE);
        panel.add(labelPhone);

        textFieldPhone = new JTextField();
        textFieldPhone.setBounds(270, 250, 200, 20);
        panel.add(textFieldPhone);

        // Password
        JLabel labelPassword = new JLabel("Password:");
        labelPassword.setBounds(35, 300, 200, 14);
        labelPassword.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelPassword.setForeground(Color.WHITE);
        panel.add(labelPassword);

        passwordField = new JPasswordField();
        passwordField.setBounds(270, 300, 200, 20);
        panel.add(passwordField);

        // Buttons
        b1 = new JButton("REGISTER");
        b1.setBounds(100, 350, 120, 30);
        b1.setForeground(Color.white);
        b1.setBackground(Color.black);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(300, 350, 120, 30);
        b2.setForeground(Color.white);
        b2.setBackground(Color.black);
        panel.add(b2);

        setUndecorated(true);
        setSize(850, 550);
        setLayout(null);
        setLocation(300, 250);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital_management_system", "root", "Malindi@2002");

            int userId = Integer.parseInt(textFieldUserId.getText());
            String name = textFieldName.getText();
            String email = textFieldEmail.getText();
            String phone = textFieldPhone.getText();
            String password = new String(passwordField.getPassword());

            // Check if User_ID or Email already exists
            String checkQuery = "SELECT * FROM users WHERE User_ID = ? OR Email = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setInt(1, userId);
            checkStmt.setString(2, email);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Error: User ID or Email already exists.");
                conn.close();
                return;
            }

            // Insert user record
            String query = "INSERT INTO users (User_ID, Name, Email, Phone, Password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, userId);
            stmt.setString(2, name);
            stmt.setString(3, email);
            stmt.setString(4, phone);
            stmt.setString(5, password);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "User Registered Successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to Register User.");
            }

            conn.close();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Invalid input format.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Register();
    }
}
