package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Appointment extends JFrame implements ActionListener {
    JButton b1, b2;
    JTextField textFieldAppointmentId, textFieldDoctorId, textFieldPatientId, textFieldAppointmentDate, textFieldAppointmentTime, textFieldStatus;

    Appointment() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/roomm.png"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(550, 150, 200, 200);
        panel.add(label);

        JLabel labelName = new JLabel("APPOINTMENT");
        labelName.setBounds(118, 11, 360, 53);
        labelName.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(labelName);

        JLabel labelName4 = new JLabel("Appointment_ID:");
        labelName4.setBounds(35, 100, 200, 14);
        labelName4.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName4.setForeground(Color.WHITE);
        panel.add(labelName4);

        textFieldAppointmentId = new JTextField();
        textFieldAppointmentId.setBounds(270, 100, 200, 14);
        panel.add(textFieldAppointmentId);

        JLabel labelName5 = new JLabel("Doctor_ID:");
        labelName5.setBounds(35, 150, 200, 14);
        labelName5.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName5.setForeground(Color.WHITE);
        panel.add(labelName5);

        textFieldDoctorId = new JTextField();
        textFieldDoctorId.setBounds(270, 150, 200, 14);
        panel.add(textFieldDoctorId);

        JLabel labelName6 = new JLabel("Patient_ID:");
        labelName6.setBounds(35, 200, 200, 14);
        labelName6.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName6.setForeground(Color.WHITE);
        panel.add(labelName6);

        textFieldPatientId = new JTextField();
        textFieldPatientId.setBounds(270, 200, 200, 14);
        panel.add(textFieldPatientId);

        JLabel labelName7 = new JLabel("Appointment_Date:");
        labelName7.setBounds(35, 250, 200, 14);
        labelName7.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName7.setForeground(Color.WHITE);
        panel.add(labelName7);

        textFieldAppointmentDate = new JTextField();
        textFieldAppointmentDate.setBounds(270, 250, 200, 14);
        panel.add(textFieldAppointmentDate);

        JLabel labelName8 = new JLabel("Appointment_Time:");
        labelName8.setBounds(35, 300, 200, 14);
        labelName8.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName8.setForeground(Color.WHITE);
        panel.add(labelName8);

        textFieldAppointmentTime = new JTextField();
        textFieldAppointmentTime.setBounds(270, 300, 200, 14);
        panel.add(textFieldAppointmentTime);

        JLabel labelName9 = new JLabel("Status");
        labelName9.setBounds(35, 350, 200, 14);
        labelName9.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName9.setForeground(Color.WHITE);
        panel.add(labelName9);

        textFieldStatus = new JTextField();
        textFieldStatus.setBounds(270, 350, 200, 14);
        panel.add(textFieldStatus);

        b1 = new JButton("ADD");
        b1.setBounds(260, 390, 120, 30);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(450, 390, 120, 30);
        panel.add(b2);

        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                dispose(); // Close the current window
            }
        });

        setUndecorated(true);
        setSize(850, 550);
        setLayout(null);
        setLocation(300, 250);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            // Ensure fields are not empty
            if (textFieldAppointmentId.getText().isEmpty() || textFieldDoctorId.getText().isEmpty() ||
                    textFieldPatientId.getText().isEmpty() || textFieldAppointmentDate.getText().isEmpty() ||
                    textFieldAppointmentTime.getText().isEmpty() || textFieldStatus.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields must be filled!");
                return;
            }

            // Validate the appointment date format (yyyy-MM-dd)
            try {
                Date.valueOf(textFieldAppointmentDate.getText());  // Will throw an exception if the format is wrong
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid date in the format yyyy-MM-dd.");
                return;
            }

            // Establish connection to the database
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management_system", "root", "Malindi@2002");

            // Check if Doctor_ID exists in the doctor table
            String doctorCheckQuery = "SELECT Doctor_ID FROM doctor WHERE Doctor_ID = ?";
            PreparedStatement doctorCheckStmt = conn.prepareStatement(doctorCheckQuery);
            int doctorId = Integer.parseInt(textFieldDoctorId.getText());
            doctorCheckStmt.setInt(1, doctorId);

            // Execute the query and check the result
            ResultSet rs = doctorCheckStmt.executeQuery();

            if (rs.next()) {
                // If doctor exists, insert the appointment
                String query = "INSERT INTO appointment (Appointment_ID, Doctor_ID, Patient_ID, Appointment_Date, Appointment_Time, Status) VALUES (?, ?, ?, ?, ?, ?)";

                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setInt(1, Integer.parseInt(textFieldAppointmentId.getText()));
                stmt.setInt(2, doctorId);
                stmt.setInt(3, Integer.parseInt(textFieldPatientId.getText()));
                stmt.setDate(4, Date.valueOf(textFieldAppointmentDate.getText()));  // Ensure the date format is correct (yyyy-MM-dd)
                stmt.setString(5, textFieldAppointmentTime.getText());
                stmt.setString(6, textFieldStatus.getText());

                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Appointment Added Successfully!");
            } else {
                // Doctor does not exist
                JOptionPane.showMessageDialog(null, "Doctor with this ID doesn't exist.");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurred: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Appointment();
    }
}