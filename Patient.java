package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class Patient extends JFrame implements ActionListener {

    JTextField textFieldID, textFieldNumber, testName, textFieldAddress, textFieldAge, textFieldContact;
    JRadioButton r1, r2;
    JLabel date;
    JButton b1, b2;

    Patient() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/patient.png"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(image));
        label.setBounds(550, 150, 200, 200);
        panel.add(label);

        JLabel labelName = new JLabel("PATIENT APPLICATION FORM");
        labelName.setBounds(118, 11, 360, 53);
        labelName.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(labelName);

        JLabel labelID = new JLabel("Patient ID:");
        labelID.setBounds(35, 76, 200, 14);
        labelID.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelID.setForeground(Color.WHITE);
        panel.add(labelID);

        textFieldID = new JTextField();
        textFieldID.setBounds(271, 73, 150, 20);
        textFieldID.setEditable(true);
        panel.add(textFieldID);

        JLabel labelNumber = new JLabel("Patient Number:");
        labelNumber.setBounds(35, 111, 200, 14);
        labelNumber.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelNumber.setForeground(Color.WHITE);
        panel.add(labelNumber);

        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(271, 111, 150, 20);
        panel.add(textFieldNumber);

        JLabel labelName1 = new JLabel("Patient Name:");
        labelName1.setBounds(35, 151, 200, 14);
        labelName1.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName1.setForeground(Color.WHITE);
        panel.add(labelName1);

        testName = new JTextField();
        testName.setBounds(271, 151, 150, 20);
        panel.add(testName);

        JLabel labelGender = new JLabel("Gender:");
        labelGender.setBounds(35, 191, 200, 14);
        labelGender.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelGender.setForeground(Color.WHITE);
        panel.add(labelGender);

        r1 = new JRadioButton("Male");
        r1.setBounds(271, 191, 80, 15);
        r1.setBackground(new Color(109, 164, 170));
        r1.setForeground(Color.WHITE);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setBounds(350, 191, 80, 15);
        r2.setBackground(new Color(109, 164, 170));
        r2.setForeground(Color.WHITE);
        panel.add(r2);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(r1);
        genderGroup.add(r2);

        JLabel labelAge = new JLabel("Age:");
        labelAge.setBounds(35, 231, 200, 14);
        labelAge.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelAge.setForeground(Color.WHITE);
        panel.add(labelAge);

        textFieldAge = new JTextField();
        textFieldAge.setBounds(271, 231, 150, 20);
        panel.add(textFieldAge);

        JLabel labelAddress = new JLabel("Address:");
        labelAddress.setBounds(35, 271, 200, 14);
        labelAddress.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelAddress.setForeground(Color.WHITE);
        panel.add(labelAddress);

        textFieldAddress = new JTextField();
        textFieldAddress.setBounds(271, 271, 150, 20);
        panel.add(textFieldAddress);

        JLabel labelContact = new JLabel("Contact:");
        labelContact.setBounds(35, 311, 200, 14);
        labelContact.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelContact.setForeground(Color.WHITE);
        panel.add(labelContact);

        textFieldContact = new JTextField();
        textFieldContact.setBounds(271, 311, 150, 20);
        panel.add(textFieldContact);

        date = new JLabel("Date: " + new Date().toString());
        date.setBounds(35, 351, 400, 14);
        date.setFont(new Font("Tahoma", Font.BOLD, 14));
        date.setForeground(Color.WHITE);
        panel.add(date);

        b1 = new JButton("ADD");
        b1.setBounds(260, 390, 120, 30);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(450, 390, 120, 30);
        panel.add(b2);

        setUndecorated(true);
        setSize(850, 550);
        setLocation(300, 250);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management_system", "root", "Malindi@2002");
            String gender = r1.isSelected() ? "Male" : "Female";

            String query = "INSERT INTO patient (Patient_ID, Patient_Name, Patient_Number, Contact, Gender, Age, Address) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, Integer.parseInt(textFieldID.getText()));
            stmt.setString(2, testName.getText());
            stmt.setInt(3, Integer.parseInt(textFieldNumber.getText()));
            stmt.setString(4, textFieldContact.getText());
            stmt.setString(5, gender);
            stmt.setInt(6, Integer.parseInt(textFieldAge.getText()));
            stmt.setString(7, textFieldAddress.getText());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Patient Added Successfully!");

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Patient();
    }
}
