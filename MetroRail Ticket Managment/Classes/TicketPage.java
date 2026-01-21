package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicketPage extends JFrame implements ActionListener
{
    JLabel fromlbl, tolbl, datelbl, personlbl, namelbl, phonelbl, imglbl;
    JComboBox<String> fromcmb, tocmb, personcmb;
    JTextField datefld, namefld, phonefld;
    JButton nextbtn, backbtn;

    Font lblFont, btnFont;
    Color btnColor;

    public TicketPage()
    {
        super("Ticket Booking");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblFont = new Font("Cambria", Font.BOLD, 18);
        btnFont = new Font("Cambria", Font.BOLD, 16);
        btnColor = new Color(255,204,0);

        ImageIcon img = new ImageIcon("Images/ticket.png");
        imglbl = new JLabel(img);
        imglbl.setLayout(null);
        add(imglbl);

        JPanel box = new JPanel(null);
        box.setBounds(140,120,420,480);
        box.setOpaque(false);
        imglbl.add(box);

        fromlbl = new JLabel("From");
        fromlbl.setBounds(30,40,150,30);
        fromlbl.setFont(lblFont);
        box.add(fromlbl);

        String[] stations = {
            "Uttara North","Uttara Middle","Uttara South",
            "Pallabi","Mirpur-11","Mirpur-10,",
            "Agargaon","Farmagate","Karwan Bazar",
            "Shahbag","DU","Motijhil"
        };

        fromcmb = new JComboBox<>(stations);
        fromcmb.setBounds(200,40,180,30);
        box.add(fromcmb);

        tolbl = new JLabel("To");
        tolbl.setBounds(30,90,150,30);
        tolbl.setFont(lblFont);
        box.add(tolbl);

        tocmb = new JComboBox<>(stations);
        tocmb.setBounds(200,90,180,30);
        box.add(tocmb);

        datelbl = new JLabel("Booking Date");
        datelbl.setBounds(30,140,150,30);
        datelbl.setFont(lblFont);
        box.add(datelbl);

        datefld = new JTextField("2026-01-21");
        datefld.setBounds(200,140,180,30);
        box.add(datefld);

        personlbl = new JLabel("No. of Person");
        personlbl.setBounds(30,190,150,30);
        personlbl.setFont(lblFont);
        box.add(personlbl);

        personcmb = new JComboBox<>(new String[]{"1","2","3","4","5"});
        personcmb.setBounds(200,190,180,30);
        box.add(personcmb);

        namelbl = new JLabel("Name");
        namelbl.setBounds(30,240,150,30);
        namelbl.setFont(lblFont);
        box.add(namelbl);

        namefld = new JTextField();
        namefld.setBounds(200,240,180,30);
        box.add(namefld);

        phonelbl = new JLabel("Phone No.");
        phonelbl.setBounds(30,290,150,30);
        phonelbl.setFont(lblFont);
        box.add(phonelbl);

        phonefld = new JTextField();
        phonefld.setBounds(200,290,180,30);
        box.add(phonefld);

        
        backbtn = new JButton("Back");
        backbtn.setBounds(60,360,140,40);
        backbtn.setFont(btnFont);
        backbtn.setBackground(btnColor);
        backbtn.addActionListener(this);
        box.add(backbtn);

        
        nextbtn = new JButton("Show Amount");
        nextbtn.setBounds(220,360,180,40);
        nextbtn.setFont(btnFont);
        nextbtn.setBackground(btnColor);
        nextbtn.addActionListener(this);
        box.add(nextbtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == backbtn)
        {
            dispose();
            new LoginPage();  
        }
        else if(ae.getSource() == nextbtn)
        {
            String from = fromcmb.getSelectedItem().toString();
            String to   = tocmb.getSelectedItem().toString();

            if(from.equals(to))
            {
                JOptionPane.showMessageDialog(
                    this,
                    "From and To destination cannot be same.\nPlease change destination!"
                );
                return;
            }

            String date = datefld.getText();
            int person  = Integer.parseInt(personcmb.getSelectedItem().toString());
            String name = namefld.getText();
            String phone= phonefld.getText();

            if(name.isEmpty() || phone.isEmpty())
            {
                JOptionPane.showMessageDialog(this,"Please fill Name and Phone!");
                return;
            }

            dispose();
            new TicketDetailsPage(from,to,date,person,name,phone);
        }
    }
}
