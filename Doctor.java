package hospital.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

public class Doctor extends JFrame implements ActionListener {
    JTextField textFieldId, textFieldName, textFieldSpecialization, textFieldContact;
    JButton b1, b2;

    Doctor() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        // Doctor Image
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/dr.png"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(image));
        label.setBounds(550, 150, 200, 200);
        panel.add(label);

        // Title
        JLabel labelTitle = new JLabel("DOCTOR INFORMATION");
        labelTitle.setBounds(118, 11, 360, 53);
        labelTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(labelTitle);

        // Doctor ID
        JLabel labelId = new JLabel("Doctor ID:");
        labelId.setBounds(35, 100, 200, 14);
        labelId.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelId.setForeground(Color.WHITE);
        panel.add(labelId);

        textFieldId = new JTextField();
        textFieldId.setBounds(270, 100, 200, 20);
        panel.add(textFieldId);

        // Doctor Name
        JLabel labelName = new JLabel("Doctor Name:");
        labelName.setBounds(35, 150, 200, 14);
        labelName.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName.setForeground(Color.WHITE);
        panel.add(labelName);

        textFieldName = new JTextField();
        textFieldName.setBounds(270, 150, 200, 20);
        panel.add(textFieldName);

        // Specialization ID
        JLabel labelSpecialization = new JLabel("Specialization ID:");
        labelSpecialization.setBounds(35, 200, 200, 14);
        labelSpecialization.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelSpecialization.setForeground(Color.WHITE);
        panel.add(labelSpecialization);

        textFieldSpecialization = new JTextField();
        textFieldSpecialization.setBounds(270, 200, 200, 20);
        panel.add(textFieldSpecialization);

        // Contact
        JLabel labelContact = new JLabel("Contact:");
        labelContact.setBounds(35, 250, 200, 14);
        labelContact.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelContact.setForeground(Color.WHITE);
        panel.add(labelContact);

        textFieldContact = new JTextField();
        textFieldContact.setBounds(270, 250, 200, 20);
        panel.add(textFieldContact);

        // Buttons
        b1 = new JButton("ADD");
        b1.setBounds(100, 300, 120, 30);
        b1.setForeground(Color.white);
        b1.setBackground(Color.black);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(300, 300, 120, 30);
        b2.setForeground(Color.white);
        b2.setBackground(Color.black);
        panel.add(b2);

        setUndecorated(true);
        setSize(850, 550);
        setLayout(null);
        setLocation(300, 250);
        setVisible(true);
    }

    // Action when "ADD" button is clicked
    public void actionPerformed(ActionEvent ae) {
        try {
            // Database Connection
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management_system", "root", "Malindi@2002");

            int doctorId = Integer.parseInt(textFieldId.getText());
            String doctorName = textFieldName.getText();
            int specializationId = Integer.parseInt(textFieldSpecialization.getText());
            String contact = textFieldContact.getText();

            // Check if Specialization_ID exists
            String checkQuery = "SELECT * FROM specialization WHERE Specialization_ID = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setInt(1, specializationId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "Error: Specialization_ID " + specializationId + " does not exist.");
                conn.close();
                return;
            }

            // Insert Doctor Record
            String query = "INSERT INTO doctor (Doctor_ID, Doctor_Name, Contact, Specialization_ID) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, doctorId);
            stmt.setString(2, doctorName);
            stmt.setString(3, contact);
            stmt.setInt(4, specializationId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Doctor Added Successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to Add Doctor.");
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
        new Doctor();
    }
}