package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class LoginPage extends JFrame implements ActionListener
{
    JLabel namelbl, passlbl, rolelbl, imglbl;
    JTextField namefld;
    JPasswordField passfld;
    JRadioButton userrb, adminrb;
    ButtonGroup bg;
    JButton lgnbtn, signbtn, backbtn;

    Font lblFont, btnFont;
    Color btnColor;

    public LoginPage()
    {
        super("Metro Login");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblFont = new Font("Cambria", Font.BOLD, 18);
        btnFont = new Font("Cambria", Font.BOLD, 16);
        btnColor = new Color(144,238,144);

        ImageIcon img = new ImageIcon("Images/login.png");
        imglbl = new JLabel(img);
        imglbl.setLayout(null);
        add(imglbl);

        JPanel boxPanel = new JPanel(null);
        boxPanel.setBounds(620,180,520,360);
        boxPanel.setOpaque(false);
        imglbl.add(boxPanel);

        
        namelbl = new JLabel("User Name:");
        namelbl.setBounds(70,40,150,30);
        namelbl.setFont(lblFont);
        boxPanel.add(namelbl);

        namefld = new JTextField();
        namefld.setBounds(190,40,220,30);
        boxPanel.add(namefld);

        
        passlbl = new JLabel("Password:");
        passlbl.setBounds(70,90,150,30);
        passlbl.setFont(lblFont);
        boxPanel.add(passlbl);

        passfld = new JPasswordField();
        passfld.setBounds(190,90,220,30);
        boxPanel.add(passfld);

        rolelbl = new JLabel("Login As:");
        rolelbl.setBounds(70,140,150,30);
        rolelbl.setFont(lblFont);
        boxPanel.add(rolelbl);

        userrb = new JRadioButton("User", true);
        userrb.setBounds(190,140,80,30);
        userrb.setOpaque(false);

        adminrb = new JRadioButton("Admin");
        adminrb.setBounds(280,140,100,30);
        adminrb.setOpaque(false);

        bg = new ButtonGroup();
        bg.add(userrb);
        bg.add(adminrb);

        boxPanel.add(userrb);
        boxPanel.add(adminrb);

        
        lgnbtn = new JButton("Login");
        lgnbtn.setBounds(100,220,100,35);
        setBtn(lgnbtn);
        boxPanel.add(lgnbtn);

        signbtn = new JButton("Sign In");
        signbtn.setBounds(220,220,100,35);
        setBtn(signbtn);
        boxPanel.add(signbtn);

        backbtn = new JButton("Back");
        backbtn.setBounds(340,220,100,35);
        setBtn(backbtn);
        boxPanel.add(backbtn);

        setVisible(true);
    }

    private void setBtn(JButton btn)
    {
        btn.setFont(btnFont);
        btn.setBackground(btnColor);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.addActionListener(this);
    }

    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == lgnbtn)
        {
            String u = namefld.getText().trim();
            String p = new String(passfld.getPassword()).trim();

            
            if(adminrb.isSelected())
            {
                if(u.equals("admin") && p.equals("admin"))
                {
                    JOptionPane.showMessageDialog(this,"Admin Login Successful!");
                    dispose();
                    new AdminDashboard();
                }
                else
                {
                    JOptionPane.showMessageDialog(this,"Invalid Admin Username or Password!");
                }
                return;
            }

            
            if(userrb.isSelected())
            {
                if(u.isEmpty() || p.isEmpty())
                {
                    JOptionPane.showMessageDialog(this,"Username and Password required!");
                    return;
                }

                if(checkLogin(u,p))
                {
                    JOptionPane.showMessageDialog(this,"Login Successful!");
                    dispose();
                    new TicketPage();
                }
                else
                {
                    JOptionPane.showMessageDialog(this,"Invalid Username or Password!");
                }
            }
        }
        else if(ae.getSource() == signbtn)
        {
            dispose();
            new Register();
        }
        else if(ae.getSource() == backbtn)
        {
            System.exit(0);
        }
    }

    
    private boolean checkLogin(String u, String p)
    {
        try
        {
            BufferedReader br = new BufferedReader(new FileReader("Datas/users.txt"));
            String line;
            while((line = br.readLine()) != null)
            {
                String[] data = line.split(",");
                if(data[0].equals(u) && data[1].equals(p))
                {
                    br.close();
                    return true;
                }
            }
            br.close();
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(this,"incorrect user/password!");
        }
        return false;
    }
}
