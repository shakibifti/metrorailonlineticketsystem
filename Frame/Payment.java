package Frame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Payment implements ActionListener {
    private JFrame frame;
    private JLabel Payment;
    private JButton backButton;
  

    public Payment() {

        frame = new JFrame("Payment");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setResizable(false);
        frame.setLayout(null);

      
        ImageIcon icon = new ImageIcon("Image/metro.jpeg");
        JLabel label = new JLabel(icon);
        label.setBounds(0, 0, 550, 700);
        frame.setContentPane(label);
        label.setLayout(null);

       
        Payment = new JLabel("Payment Successful!");
        

        Payment.setBounds(65, 50, 400, 50);
        Payment.setFont(new Font("Arial", Font.BOLD, 35));
        Payment.setForeground(new Color(76, 175, 80));
        label.add(Payment);

       
        backButton = new JButton("Return");
        backButton.setBounds(150, 150, 200, 50);
        
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(new Color(76, 175, 80));
        label.add(backButton);

        backButton.addActionListener(this);


        frame.setLocationRelativeTo(null); 
        
        frame.setVisible(true);
       

       
    }
    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        if (e.getSource() == backButton) {
            frame.dispose();
            new Login(); 
        }
    }

    public static void main(String[] args) {
        new Payment();
    }
    
}
