package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PaymentPage extends JFrame implements ActionListener
{
    JLabel imglbl;
    JTextField nameField, cardField, validField, cvvField;
    JButton confirmButton, exitButton, backButton;

    Font titleFont, labelFont, fieldFont, btnFont;

    
    String from, to, date, name, phone;
    int person, totalCost;

    public PaymentPage(String from, String to, String date,
                       int person, String name, String phone,
                       int totalCost)
    {
        this.from = from;
        this.to = to;
        this.date = date;
        this.person = person;
        this.name = name;
        this.phone = phone;
        this.totalCost = totalCost;

        setTitle("Payment");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        ImageIcon bg = new ImageIcon("Images/payment.png"); 
        imglbl = new JLabel(bg);
        imglbl.setLayout(null);
        add(imglbl);

        
        titleFont = new Font("Segoe UI Black", Font.PLAIN, 22);
        labelFont = new Font("Segoe UI", Font.PLAIN, 18);
        fieldFont = new Font("Segoe UI", Font.PLAIN, 18);
        btnFont   = new Font("Segoe UI SemiBold", Font.PLAIN, 20);

        
        backButton = new JButton("<< Back");
        backButton.setBounds(30,25,140,45);
        backButton.setFont(btnFont);
        backButton.setBackground(new Color(46,117,182));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        imglbl.add(backButton);

        
        JPanel box = new JPanel(null);
        box.setBounds(700,140,500,440);
        box.setOpaque(false);
        imglbl.add(box);


        JLabel titleLbl = new JLabel("Complete Your Payment");
        titleLbl.setBounds(80,20,350,40);
        titleLbl.setFont(titleFont);
        box.add(titleLbl);

        
        JLabel acceptLbl = new JLabel("We Accept Only");
        acceptLbl.setBounds(40,80,200,30);
        acceptLbl.setFont(new Font("Segoe UI SemiBold",Font.PLAIN,20));
        box.add(acceptLbl);

        
        JLabel visaLbl = new JLabel(new ImageIcon("Images/Visa.png"));
        visaLbl.setBounds(230,75,80,40);
        box.add(visaLbl);

        JLabel masterLbl = new JLabel(new ImageIcon("Images/Master.png"));
        masterLbl.setBounds(320,75,80,40);
        box.add(masterLbl);

        
        JLabel cardLbl = new JLabel("Card Details");
        cardLbl.setBounds(40,140,200,30);
        cardLbl.setFont(new Font("Segoe UI SemiBold",Font.PLAIN,20));
        box.add(cardLbl);

        box.add(makeLabel("Name On Card :",40,185));
        nameField = makeField(200,185);
        box.add(nameField);

        box.add(makeLabel("Card Number :",40,230));
        cardField = makeField(200,230);
        box.add(cardField);

        box.add(makeLabel("Valid On :",40,275));
        validField = new JTextField();
        validField.setBounds(200,275,100,30);
        validField.setFont(fieldFont);
        box.add(validField);

        box.add(makeLabel("CVV Code :",320,275));
        cvvField = new JTextField();
        cvvField.setBounds(420,275,70,30);
        cvvField.setFont(fieldFont);
        box.add(cvvField);

    
        exitButton = new JButton("EXIT");
        exitButton.setBounds(60,330,140,45);
        exitButton.setFont(btnFont);
        exitButton.setBackground(new Color(192,0,0));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusable(false);
        exitButton.addActionListener(this);
        box.add(exitButton);

        confirmButton = new JButton("Confirm Payment");
        confirmButton.setBounds(230,330,220,45);
        confirmButton.setFont(btnFont);
        confirmButton.setBackground(new Color(46,117,182));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setFocusable(false);
        confirmButton.addActionListener(this);
        box.add(confirmButton);

        setVisible(true);
    }

    private JLabel makeLabel(String text,int x,int y)
    {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x,y,160,30);
        lbl.setFont(labelFont);
        return lbl;
    }

    private JTextField makeField(int x,int y)
    {
        JTextField f = new JTextField();
        f.setBounds(x,y,260,30);
        f.setFont(fieldFont);
        return f;
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == backButton)
        {
            dispose();
            new TicketDetailsPage(from,to,date,person,name,phone);
        }
        else if(e.getSource() == exitButton)
        {
            System.exit(0);
        }
        else if(e.getSource() == confirmButton)
        {
            if(nameField.getText().isEmpty() ||
               cardField.getText().isEmpty() ||
               validField.getText().isEmpty() ||
               cvvField.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            dispose();
            new PaySuccessPage();  
        }
    }
}
