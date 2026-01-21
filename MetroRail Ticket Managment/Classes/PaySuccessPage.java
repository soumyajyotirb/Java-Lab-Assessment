package Classes; 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PaySuccessPage extends JFrame implements ActionListener
{
    JLabel imglbl;
    JButton exitBtn;

    public PaySuccessPage()
    {
        setTitle("Payment Successful");
        setSize(800,500);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        ImageIcon img = new ImageIcon("Images/paysuccess.png"); 
        imglbl = new JLabel(img);
        imglbl.setLayout(null);
        add(imglbl);

        
        exitBtn = new JButton("EXIT");
        exitBtn.setBounds(630,420,130,40);
        exitBtn.setFont(new Font("Cambria",Font.BOLD,18));
        exitBtn.setBackground(new Color(0,100,0));
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);
        exitBtn.addActionListener(this);
        imglbl.add(exitBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == exitBtn)
        {
            System.exit(0); 
        }
    }
}
