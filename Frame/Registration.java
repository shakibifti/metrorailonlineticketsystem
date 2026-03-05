package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import AccountFolder.User;
import AccountFolder.Card; 
import java.io.*;

public class Registration implements ActionListener
{
    private JFrame frame;
    private JLabel name, email, password, gender,addcard,cardNUM, cardYear, CardCode;
    private JTextField nameField, emailField, cardYearField, cardNumberField,cardCode;
    private JPasswordField passwordField;
    private JButton registerButton,backButton;
    private JComboBox<String> genderComboBox;

    public Registration() {
        frame = new JFrame("Registration");
        frame.setSize(550, 700);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        ImageIcon icon = new ImageIcon("Image/metro.jpeg");
        JLabel label = new JLabel(icon);
        label.setBounds(0, 0, 550, 700);
        frame.setContentPane(label);
        label.setLayout(null);

       
        name = new JLabel("Name:");
        name.setBounds(50, 100, 100, 30);
        name.setForeground(new Color(0,0,0));
        label.add(name);

        
        nameField = new JTextField();
        nameField.setBounds(150, 100, 200, 30);
        nameField.setBackground(new Color(255, 255, 255));
        nameField.setForeground(new Color(0, 0, 0));
        label.add(nameField);

        
        email = new JLabel("Email:");
        email.setBounds(50, 150, 100, 30);
        email.setForeground(new Color(0,0,0));
        label.add(email);

       
        emailField = new JTextField();
        emailField.setBounds(150, 150, 200, 30);
        emailField.setBackground(new Color(255, 255, 255));
        emailField.setForeground(new Color(0, 0, 0));
        label.add(emailField);

        
        password = new JLabel("Password:");
        password.setBounds(50, 200, 100, 30);
        password.setForeground(new Color(0,0,0));
        label.add(password);

        
        passwordField = new JPasswordField();
        passwordField.setBounds(150, 200, 200, 30);
        passwordField.setBackground(new Color(255, 255, 255));
        passwordField.setForeground(new Color(0, 0, 0));
        label.add(passwordField);

        
        gender = new JLabel("Gender:");
        gender.setBounds(50, 250, 100, 30);
        gender.setForeground(new Color(0, 0, 0));
        label.add(gender);

        
        genderComboBox = new JComboBox<>(new String[]{"Male", "Female", "Others"});
        genderComboBox.setBounds(150, 250, 200, 30);
        genderComboBox.setBackground(new Color(255, 255, 255));
        genderComboBox.setForeground(new Color(0, 0, 0));
        label.add(genderComboBox);

       
        addcard = new JLabel("Add Credit Card or Debit Card:");
        addcard.setBounds(50, 300, 200, 30);
        addcard.setForeground(new Color(0, 0, 0));
        label.add(addcard);
       
        cardNumberField = new JTextField();
        cardNumberField.setBounds(50, 380, 200, 30);
        cardNumberField.setBackground(new Color(255, 255, 255));
        cardNumberField.setForeground(new Color(0, 0, 0));
        label.add(cardNumberField);
       
        cardYearField = new JTextField();
        cardYearField.setBounds(270, 380, 80, 30);
        cardYearField.setBackground(new Color(255, 255, 255));
        cardYearField.setForeground(new Color(0, 0, 0));
        label.add(cardYearField);
       
        cardCode = new JTextField();
        cardCode.setBounds(370, 380, 80, 30);
        cardCode.setBackground(new Color(255, 255, 255));
        cardCode.setForeground(new Color(0, 0, 0));
        label.add(cardCode);
        
        cardNUM = new JLabel("Card Number:");
        cardNUM.setBounds(50, 350, 100, 30);
        cardNUM.setForeground(new Color(255, 0, 0));
        label.add(cardNUM);
       
        cardYear = new JLabel(" Year:");
        cardYear.setBounds(278, 350, 100, 30);
        cardYear.setForeground(new Color(255, 0, 0));
        label.add(cardYear);
       
        CardCode = new JLabel("Card Code:");
        CardCode.setBounds(370, 350, 100, 30);
        CardCode.setForeground(new Color(255, 0, 0));
        label.add(CardCode);
       
        

       
        registerButton = new JButton("Register");
        registerButton.setBounds(200, 450, 100, 30);
        registerButton.setBackground(Color.WHITE);
        registerButton.setForeground(new Color(76, 175, 80));
        registerButton.setFocusable(false);
        registerButton.addActionListener(this);
        label.add(registerButton);

       
        backButton = new JButton("Back");
        backButton.setBounds(50, 450, 100, 30);
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(new Color(76, 175, 80));
        backButton.setFocusable(false);
        backButton.addActionListener(this); 
        label.add(backButton);



        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String gender = (String) genderComboBox.getSelectedItem();
            String cardNumber = cardNumberField.getText().trim();
            String cardYear = cardYearField.getText().trim();
            String cardCodeStr = cardCode.getText().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() ||
                cardNumber.isEmpty() || cardYear.isEmpty() || cardCodeStr.isEmpty()) 
            {
                JOptionPane.showMessageDialog(frame, "All fields are required.");
                return;
            }
            if (!email.contains("@") || !email.contains(".")) 
            {
                JOptionPane.showMessageDialog(frame, "Invalid email format.");
                return;
            }
            if (password.length() < 4) 
            {
                JOptionPane.showMessageDialog(frame, "Password must be at least 4 characters.");
                return;
            }
            if (isEmailRegistered(email)) 
            {
                JOptionPane.showMessageDialog(frame, "Email already registered.");
                return;
            }

            if (!cardNumber.matches("\\d{16}")) 
            {
                JOptionPane.showMessageDialog(frame, "Card number must be 16 digits.");
                return;
            }
            Card card = new Card(cardNumber, cardYear, cardCodeStr);
            User newUser = new User(name, password, email, card);

            try (java.io.BufferedWriter writer = new java.io.BufferedWriter(new java.io.FileWriter("users.txt", true))) {
                writer.write(newUser.getUsername() + "," + newUser.getEmail() + "," + newUser.getPassword()
                    + "," + card.getCardNumber() + "," + card.getCardYear() + "," + card.getCardCode());
                writer.newLine();
            } catch (java.io.IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error saving user.");
                return;
            }
            JOptionPane.showMessageDialog(frame, "Registration successful! Please login.");
            frame.dispose();
            new Login(); 
        } else if (e.getSource() == backButton) {
            frame.dispose();
            new Login(); 
        }
    }

    private boolean isEmailRegistered(String email) {
        java.io.File file = new java.io.File("users.txt");
        if (!file.exists()) {
            return false;
        }
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 1 && parts[1].equalsIgnoreCase(email)) {
                    return true;
                }
            }
        } catch (java.io.IOException e) {
            
            JOptionPane.showMessageDialog(frame, "Error");
            return false;
        }
        return false;
    }

    public static void main(String[] args) 
    {
        new Registration();
    }
}
