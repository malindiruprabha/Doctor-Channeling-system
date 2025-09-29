package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Payment extends JFrame implements ActionListener {
    JTextField textFieldPaymentId, textFieldAmount, textFieldPaymentDate, textFieldPaymentMethod, textFieldAppointmentId;
    JButton b1, b2;

    Payment() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/payment.png"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(image));
        label.setBounds(550, 150, 200, 200);
        panel.add(label);

        // Title
        JLabel labelTitle = new JLabel("PAYMENT INFORMATION");
        labelTitle.setBounds(118, 11, 360, 53);
        labelTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(labelTitle);

        // Payment ID
        JLabel labelPaymentId = new JLabel("Payment ID:");
        labelPaymentId.setBounds(35, 100, 200, 14);
        labelPaymentId.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelPaymentId.setForeground(Color.WHITE);
        panel.add(labelPaymentId);

        textFieldPaymentId = new JTextField();
        textFieldPaymentId.setBounds(270, 100, 200, 20);
        panel.add(textFieldPaymentId);

        // Amount
        JLabel labelAmount = new JLabel("Amount:");
        labelAmount.setBounds(35, 150, 200, 14);
        labelAmount.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelAmount.setForeground(Color.WHITE);
        panel.add(labelAmount);

        textFieldAmount = new JTextField();
        textFieldAmount.setBounds(270, 150, 200, 20);
        panel.add(textFieldAmount);

        // Payment Date
        JLabel labelPaymentDate = new JLabel("Payment Date:");
        labelPaymentDate.setBounds(35, 200, 200, 14);
        labelPaymentDate.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelPaymentDate.setForeground(Color.WHITE);
        panel.add(labelPaymentDate);

        textFieldPaymentDate = new JTextField();
        textFieldPaymentDate.setBounds(270, 200, 200, 20);
        panel.add(textFieldPaymentDate);

        // Payment Method
        JLabel labelPaymentMethod = new JLabel("Payment Method:");
        labelPaymentMethod.setBounds(35, 250, 200, 14);
        labelPaymentMethod.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelPaymentMethod.setForeground(Color.WHITE);
        panel.add(labelPaymentMethod);

        textFieldPaymentMethod = new JTextField();
        textFieldPaymentMethod.setBounds(270, 250, 200, 20);
        panel.add(textFieldPaymentMethod);

        // Appointment ID
        JLabel labelAppointmentId = new JLabel("Appointment ID:");
        labelAppointmentId.setBounds(35, 300, 200, 14);
        labelAppointmentId.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelAppointmentId.setForeground(Color.WHITE);
        panel.add(labelAppointmentId);

        textFieldAppointmentId = new JTextField();
        textFieldAppointmentId.setBounds(270, 300, 200, 20);
        panel.add(textFieldAppointmentId);

        // Buttons
        b1 = new JButton("ADD");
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

    // Action when "ADD" button is clicked
    public void actionPerformed(ActionEvent ae) {
        try {
            // Database Connection
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management_system", "root", "Malindi@2002");

            int paymentId = Integer.parseInt(textFieldPaymentId.getText());
            String amount = textFieldAmount.getText();
            String paymentDate = textFieldPaymentDate.getText();
            String paymentMethod = textFieldPaymentMethod.getText();
            int appointmentId = Integer.parseInt(textFieldAppointmentId.getText());

            // Check if Appointment_ID exists
            String checkQuery = "SELECT * FROM appointment WHERE Appointment_ID = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setInt(1, appointmentId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "Error: Appointment_ID " + appointmentId + " does not exist.");
                conn.close();
                return;
            }

            // Insert Payment Record
            String query = "INSERT INTO payment (Payment_ID, Amount, Payment_Date, Payment_Method, Appointment_ID) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, paymentId);
            stmt.setString(2, amount);
            stmt.setString(3, paymentDate);
            stmt.setString(4, paymentMethod);
            stmt.setInt(5, appointmentId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Payment Added Successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to Add Payment.");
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
        new Payment();
    }
}
