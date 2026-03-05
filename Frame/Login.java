package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Login implements ActionListener
{
    
    private JFrame frame;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton,eyeButton,registerButton;
    
    private boolean passwordVisible = false;

    public Login()
    {
        frame  = new JFrame("Login");
        frame.setSize(550, 700);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


       
        ImageIcon icon = new ImageIcon("Image\\metro.jpeg");
        JLabel label = new JLabel(icon);
        label.setBounds(0, 0, 550, 700);
        frame.setContentPane(label);
        label.setLayout(null);


       
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 50, 100, 30);
        emailLabel.setForeground(new Color(0,0,0)); 
        frame.add(emailLabel);

      
        emailField = new JTextField();
        emailField.setBounds(150, 50, 200, 30);
        emailField.setBackground(new Color(255, 255, 255));
        emailField.setForeground(new Color(0, 0, 0)); 
        frame.add(emailField);

       
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 100, 100, 30);
        passwordLabel.setForeground(new Color(0,0,0)); 
        frame.add(passwordLabel);
        
        
        passwordField = new JPasswordField();
        passwordField.setBounds(150, 100, 200, 30);
        passwordField.setBackground(new Color(255, 255, 255)); 
        frame.add(passwordField);

        
        eyeButton = new JButton("\uD83D\uDC41"); 
        eyeButton.setBounds(360, 100, 50, 30);
        eyeButton.setBackground(new Color(128, 128, 128)); 
        eyeButton.setFocusable(false);
        frame.add(eyeButton);

        
        loginButton = new JButton("Login");
        loginButton.setBounds(200, 150, 100, 30);
        loginButton.setBackground(Color.WHITE); 
        loginButton.setForeground(new Color(76, 175, 80)); 
        frame.add(loginButton);

        
        registerButton = new JButton("Register");
        registerButton.setBounds(200, 200, 100, 30);
        registerButton.setBackground(Color.WHITE); 
        registerButton.setForeground(new Color(76, 175, 80));
        frame.add(registerButton);
        
        
        loginButton.addActionListener(this);
        registerButton.addActionListener(this);

        
        eyeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                passwordVisible = !passwordVisible;
                if (passwordVisible) {
                    passwordField.setEchoChar((char)0); 
                } else {
                    passwordField.setEchoChar('\u2022'); 
                }
            }
        });

        
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);


    }

    
    public void actionPerformed(ActionEvent e) 
    {
        if(e.getSource() == loginButton) 
        {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if(email.isEmpty() || password.isEmpty()) 
            {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            } 
            else 
            {
               
                boolean found = false;
                try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        String[] parts = line.split(",");
                        if (parts.length >= 3) {
                            String fileEmail = parts[1].trim();
                            String filePassword = parts[2].trim();
                            if (fileEmail.equalsIgnoreCase(email) && filePassword.equals(password)) {
                                found = true;
                                break;
                            }
                        }
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Error reading user data.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (found) {
                    JOptionPane.showMessageDialog(frame, "Login successful!");
                    frame.dispose();
                    new DashBoard();
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid email or password.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } 
        else if (e.getSource() == registerButton) 
        {
            frame.dispose();
            new Registration();
        }
    }
    
    public static void main(String[] args) 
    {
        new Login();
    }

    



}
