package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashBoard implements ActionListener
{
    private JFrame frame;
    private JLabel welcome, welcome2, text1, text2, quantity, label,totalamount;
    private JComboBox<String> comboBox1, comboBox2, quantiBox;

    private JTextField totalamounttext;
    private JButton Confirm,Payment;

    public DashBoard() 
    {
        frame = new JFrame("Dhaka Metro Railway");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(550, 700);
        frame.setResizable(false);
        frame.setLayout(null);

        
        ImageIcon icon = new ImageIcon("Image\\metro.jpeg");
        label = new JLabel(icon);
        label.setBounds(0, 0, 550, 700);
        frame.setContentPane(label);
        label.setLayout(null);

        
        welcome = new JLabel("WELCOME TO DHAKA");
        welcome.setBounds(70, 40, 400, 50);
        welcome.setFont(new Font("Arial", Font.BOLD, 35));
        welcome.setForeground(new Color(76, 175, 80));
        label.add(welcome);

       
        welcome2 = new JLabel("METRO-RAIL");
        welcome2.setBounds(150, 90, 400, 50);
        welcome2.setFont(new Font("Arial", Font.BOLD, 35));
        welcome2.setForeground(new Color(76, 175, 80));
        label.add(welcome2);

        
        text1 = new JLabel("Select Your Location:");
        text1.setBounds(50, 150, 200, 50);
        label.add(text1);

       
        text2 = new JLabel("Select Your Destination:");
        text2.setBounds(50, 220, 200, 50);
        label.add(text2);

       
        quantity = new JLabel("Enter Quantity:");
        quantity.setBounds(50, 290, 200, 50);
        label.add(quantity);

       
        Confirm = new JButton("Confirm");
        Confirm.setBounds(50, 420, 100, 30);
        Confirm.setBackground(new Color(76, 175, 80));
        label.add(Confirm);

       
        quantiBox = new JComboBox<>(new String[] { "1", "2", "3", "4", "5" });
        quantiBox.setBounds(270, 300, 150, 30);
        label.add(quantiBox);

      
        comboBox1 = new JComboBox<>(new String[] { "Choose Option", "Uttara North", "Uttara Centre", "Uttara South", "Pallabi", "Mirpur 11",
                "Mirpur 10", "Kazipara", "Shewrapara", "Agargaon", "Bijoy Sarani",
                "Farmgate", "Karwan Bazar", "Shahbag", "Dhaka University", "Bangladesh Secretariat", "Motijheel" });
        comboBox1.setBounds(270, 165, 150, 30);
        label.add(comboBox1);


        
        comboBox2 = new JComboBox<>(new String[] { "Choose Option", "Uttara North", "Uttara Centre", "Uttara South", "Pallabi", "Mirpur 11",
                "Mirpur 10", "Kazipara", "Shewrapara", "Agargaon", "Bijoy Sarani",
                "Farmgate", "Karwan Bazar", "Shahbag", "Dhaka University", "Bangladesh Secretariat", "Motijheel" });
        comboBox2.setBounds(270, 235, 150, 30);
        label.add(comboBox2);

       
        totalamount = new JLabel("Total Amount:");
        totalamount.setBounds(50, 360, 200, 50);
        totalamount.setFont(new Font("Arial", Font.BOLD, 20));
        totalamount.setForeground(new Color(76, 175, 80));
        label.add(totalamount);

       
        totalamounttext = new JTextField();
        totalamounttext.setBounds(270, 370, 150, 30);
        totalamounttext.setEditable(false); 
        totalamounttext.setBackground(new Color(255, 255, 255)); 
        totalamounttext.setForeground(new Color(0, 0, 0)); 
        label.add(totalamounttext);

       
        Payment = new JButton("Payment");
        Payment.setBounds(200, 420, 100, 30);
        Payment.setBackground(new Color(76, 175, 80));
        label.add(Payment);
       
        Payment.addActionListener(this);

        Confirm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String from = (String) comboBox1.getSelectedItem();
                String to = (String) comboBox2.getSelectedItem();
                String quantityStr = (String) quantiBox.getSelectedItem();
                if (from.equals("Choose Option") || to.equals("Choose Option")) {
                    JOptionPane.showMessageDialog(frame, "Please select both stations.");
                    return;
                }
                if (from.equals(to)) {
                    JOptionPane.showMessageDialog(frame, "Source and destination cannot be the same.");
                    return;
                }
                int quantity = Integer.parseInt(quantityStr);

                
                String[] stations = {
                    "Uttara North", "Uttara Centre", "Uttara South", "Pallabi", "Mirpur 11",
                    "Mirpur 10", "Kazipara", "Shewrapara", "Agargaon", "Bijoy Sarani",
                    "Farmgate", "Karwan Bazar", "Shahbag", "Dhaka University",
                    "Bangladesh Secretariat", "Motijheel"
                };
                int fromIndex = -1, toIndex = -1;
                for (int i = 0; i < stations.length; i++) {
                    if (stations[i].equals(from)) fromIndex = i;
                    if (stations[i].equals(to)) toIndex = i;
                }
                int diff = Math.abs(fromIndex - toIndex);
                int pricePerTicket = 0;
                if (diff > 0) {
                    pricePerTicket = 10 + (10 * (diff - 1));
                }
                int totalAmount = pricePerTicket * quantity;
                totalamounttext.setText(String.valueOf(totalAmount));
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Payment) {
            String from = (String) comboBox1.getSelectedItem();
            String to = (String) comboBox2.getSelectedItem();
            String quantityStr = (String) quantiBox.getSelectedItem();
            String totalAmount = totalamounttext.getText().trim();

            if (from.equals("Choose Option") || to.equals("Choose Option") ||
                quantityStr == null || quantityStr.isEmpty() ||
                totalAmount.isEmpty() || totalAmount.equals("0")) {
                JOptionPane.showMessageDialog(frame, "Please fill up all fields and confirm your selection before proceeding to payment.");
                return;
            }

             new Payment();
             frame.dispose(); 
        }
    }

    public static void main(String[] args) {
        new DashBoard();
    }    
}