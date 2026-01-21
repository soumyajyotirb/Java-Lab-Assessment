package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicketDetailsPage extends JFrame implements ActionListener
{
    JLabel imglbl;
    Font lblFont, totalFont;
    JButton payBtn, backBtn;

    String from, to, date, name, phone;
    int person, totalCost;

    public TicketDetailsPage(
            String from, String to, String date,
            int person, String name, String phone)
    {
        this.from = from;
        this.to = to;
        this.date = date;
        this.person = person;
        this.name = name;
        this.phone = phone;

        setSize(1280,720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon img = new ImageIcon("Images/ticketdetails.png");
        imglbl = new JLabel(img);
        imglbl.setLayout(null);
        add(imglbl);

        lblFont   = new Font("Cambria", Font.BOLD, 16);
        totalFont = new Font("Cambria", Font.BOLD, 28);

        JPanel box = new JPanel(null);
        box.setBounds(650,110,520,500);
        box.setOpaque(false);
        imglbl.add(box);

        int y = 40;

        box.add(lbl("From :",40,y)); box.add(fld(from,200,y)); y+=45;
        box.add(lbl("To :",40,y)); box.add(fld(to,200,y)); y+=45;
        box.add(lbl("Booking Date :",40,y)); box.add(fld(date,200,y)); y+=45;
        box.add(lbl("No. of Person :",40,y)); box.add(fld(""+person,200,y)); y+=45;
        box.add(lbl("Name :",40,y)); box.add(fld(name,200,y)); y+=45;
        box.add(lbl("Phone :",40,y)); box.add(fld(phone,200,y)); y+=45;

        int fare = calculateFare(from,to);
        totalCost = fare * person;

        box.add(lbl("Fare (Per Person) :",40,y));
        box.add(fld(""+fare,200,y)); y+=60;

        JLabel totalLbl = new JLabel("Total Cost : " + totalCost);
        totalLbl.setBounds(140,y,350,40);
        totalLbl.setFont(totalFont);
        totalLbl.setForeground(Color.RED);
        box.add(totalLbl);

        backBtn = new JButton("Back");
        backBtn.setBounds(60,y+70,160,45);
        styleBtn(backBtn);
        box.add(backBtn);

        // ===== Proceed to Payment =====
        payBtn = new JButton("Proceed to Payment");
        payBtn.setBounds(240,y+70,240,45);
        styleBtn(payBtn);
        box.add(payBtn);

        setVisible(true);
    }

    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == backBtn)
        {
            dispose();
            new TicketPage();   
        }
        else if(ae.getSource() == payBtn)
        {
            dispose();

            
            new PaymentPage(
                    from,
                    to,
                    date,
                    person,
                    name,
                    phone,
                    totalCost
            );
        }
    }

    private void styleBtn(JButton btn)
    {
        btn.setFont(new Font("Cambria",Font.BOLD,18));
        btn.setBackground(new Color(255,204,0));
        btn.setForeground(Color.BLACK);
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        btn.setFocusPainted(false);
        btn.addActionListener(this);
    }

    private int calculateFare(String from,String to)
    {
        int diff = Math.abs(stIndex(from) - stIndex(to));
        if(diff == 1) return 20;
        else if(diff == 2) return 30;
        else return 50;
    }

    private int stIndex(String s)
    {
        switch(s)
        {
            case "Uttara North": return 1;
            case "Uttara Middle": return 2;
            case "Uttara South": return 3;
            case "Pallabi": return 4;
            case "Mirpur-11": return 5;
            case "Mirpur-10,": return 6;
            case "Agargaon": return 7;
            case "Farmagate": return 8;
            case "Karwan Bazar": return 9;
            case "Shahbag": return 10;
            case "DU": return 11;
            case "Motijhil": return 12;
        }
        return 1;
    }

    private JLabel lbl(String t,int x,int y)
    {
        JLabel l = new JLabel(t);
        l.setBounds(x,y,170,30);
        l.setFont(lblFont);
        return l;
    }

    private JTextField fld(String v,int x,int y)
    {
        JTextField f = new JTextField(v);
        f.setBounds(x,y,260,30);
        f.setEditable(false);
        return f;
    }
}
