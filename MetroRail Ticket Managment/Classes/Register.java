package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Register extends JFrame implements ActionListener
{
    JLabel remaillbl, rnamelbl, runamelbl, rpasslbl, rcpasslbl, imglbl;
    JTextField remailfld, rnamefld, runamefld;
    JPasswordField rpassfld, rcpassfld;
    JButton rsgnbtn, rbackbtn;
    JPanel boxPanel;

    Font lblFont, btnFont;
    Color btnColor;

    public Register()
    {
        setTitle("Registration");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblFont = new Font("Cambria", Font.BOLD, 18);
        btnFont = new Font("Cambria", Font.BOLD, 16);
        btnColor = new Color(144,238,144);

        ImageIcon img = new ImageIcon("Images/register.png");
        imglbl = new JLabel(img);
        imglbl.setLayout(null);
        add(imglbl);

        boxPanel = new JPanel(null);
        boxPanel.setBounds(620,180,520,420);
        boxPanel.setOpaque(false);
        imglbl.add(boxPanel);

        // ===== Fields =====
        remaillbl = new JLabel("Email:");
        remaillbl.setBounds(60,40,150,30);
        remaillbl.setFont(lblFont);
        boxPanel.add(remaillbl);

        remailfld = new JTextField();
        remailfld.setBounds(190,40,220,30);
        boxPanel.add(remailfld);

        rnamelbl = new JLabel("Name:");
        rnamelbl.setBounds(60,90,150,30);
        rnamelbl.setFont(lblFont);
        boxPanel.add(rnamelbl);

        rnamefld = new JTextField();
        rnamefld.setBounds(190,90,220,30);
        boxPanel.add(rnamefld);

        runamelbl = new JLabel("Username:");
        runamelbl.setBounds(60,140,150,30);
        runamelbl.setFont(lblFont);
        boxPanel.add(runamelbl);

        runamefld = new JTextField();
        runamefld.setBounds(190,140,220,30);
        boxPanel.add(runamefld);

        rpasslbl = new JLabel("Password:");
        rpasslbl.setBounds(60,190,150,30);
        rpasslbl.setFont(lblFont);
        boxPanel.add(rpasslbl);

        rpassfld = new JPasswordField();
        rpassfld.setBounds(190,190,220,30);
        boxPanel.add(rpassfld);

        rcpasslbl = new JLabel("Confirm Pass:");
        rcpasslbl.setBounds(60,240,180,30);
        rcpasslbl.setFont(lblFont);
        boxPanel.add(rcpasslbl);

        rcpassfld = new JPasswordField();
        rcpassfld.setBounds(190,240,220,30);
        boxPanel.add(rcpassfld);

        // ===== Buttons =====
        rsgnbtn = new JButton("Sign Up");
        rsgnbtn.setBounds(140,320,120,35);
        setBtn(rsgnbtn);
        boxPanel.add(rsgnbtn);

        rbackbtn = new JButton("Back");
        rbackbtn.setBounds(300,320,120,35);
        setBtn(rbackbtn);
        boxPanel.add(rbackbtn);

        setVisible(true);
    }

    private void setBtn(JButton btn)
    {
        btn.setFont(btnFont);
        btn.setBackground(btnColor);
        btn.setFocusPainted(false);
        btn.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == rsgnbtn)
        {
            String email = remailfld.getText().trim();
            String name  = rnamefld.getText().trim();
            String user  = runamefld.getText().trim();
            String pass  = new String(rpassfld.getPassword());
            String cpass = new String(rcpassfld.getPassword());

            if(email.isEmpty() || name.isEmpty() || user.isEmpty() || pass.isEmpty() || cpass.isEmpty())
            {
                JOptionPane.showMessageDialog(this,"Fill all fields!");
                return;
            }
            if(!pass.equals(cpass))
            {
                JOptionPane.showMessageDialog(this,"Password not match!");
                return;
            }

            saveUser(user, pass, email, name);
            JOptionPane.showMessageDialog(this,"Registration Successful!");
            dispose();
            new LoginPage();
        }
        else if(ae.getSource() == rbackbtn)
        {
            dispose();
            new LoginPage();
        }
    }

    // ===== Save to TXT =====
    private void saveUser(String u, String p, String e, String n)
    {
        try
        {
            FileWriter fw = new FileWriter("Datas/users.txt", true);
            fw.write(u + "," + p + "," + e + "," + n + "\n");
            fw.close();
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this,"File Error!");
        }
    }
}
