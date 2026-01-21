package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class AdminAddUser extends JFrame implements ActionListener
{
    Container c;
    JLabel imgLbl, titleLbl;
    JLabel emailLbl, nameLbl, userLbl, passLbl, cpassLbl;
    JTextField emailFld, nameFld, userFld;
    JPasswordField passFld, cpassFld;

    JButton createBtn, backBtn, exitBtn;

    Font titleFont, lblFont, btnFont;

    public AdminAddUser()
    {
        setTitle("Add User");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        c = getContentPane();
        c.setLayout(null);
        c.setBackground(Color.WHITE);

        titleFont = new Font("Segoe UI Black", Font.BOLD, 34);
        lblFont   = new Font("Segoe UI", Font.PLAIN, 18);
        btnFont   = new Font("Segoe UI SemiBold", Font.PLAIN, 18);

        
        ImageIcon img = new ImageIcon("Images/adduser.png"); 
        imgLbl = new JLabel(img);
        imgLbl.setBounds(0,0,600,720);
        c.add(imgLbl);

        
        titleLbl = new JLabel("Add User");
        titleLbl.setBounds(760,40,300,40);
        titleLbl.setFont(titleFont);
        c.add(titleLbl);

        emailLbl = new JLabel("Email:");
        emailLbl.setBounds(720,130,150,30);
        emailLbl.setFont(lblFont);
        c.add(emailLbl);

        emailFld = new JTextField();
        emailFld.setBounds(870,130,260,30);
        c.add(emailFld);

        nameLbl = new JLabel("Name:");
        nameLbl.setBounds(720,180,150,30);
        nameLbl.setFont(lblFont);
        c.add(nameLbl);

        nameFld = new JTextField();
        nameFld.setBounds(870,180,260,30);
        c.add(nameFld);

        userLbl = new JLabel("Username:");
        userLbl.setBounds(720,230,150,30);
        userLbl.setFont(lblFont);
        c.add(userLbl);

        userFld = new JTextField();
        userFld.setBounds(870,230,260,30);
        c.add(userFld);

        passLbl = new JLabel("Password:");
        passLbl.setBounds(720,280,150,30);
        passLbl.setFont(lblFont);
        c.add(passLbl);

        passFld = new JPasswordField();
        passFld.setBounds(870,280,260,30);
        c.add(passFld);

        cpassLbl = new JLabel("Confirm Password:");
        cpassLbl.setBounds(720,330,180,30);
        cpassLbl.setFont(lblFont);
        c.add(cpassLbl);

        cpassFld = new JPasswordField();
        cpassFld.setBounds(870,330,260,30);
        c.add(cpassFld);

        
        createBtn = new JButton("Create");
        createBtn.setBounds(720,420,140,45);
        styleBtn(createBtn);
        c.add(createBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(890,420,140,45);
        styleBtn(backBtn);
        c.add(backBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(1060,420,140,45);
        styleBtn(exitBtn);
        c.add(exitBtn);

        setVisible(true);
    }

    
    private void styleBtn(JButton btn)
    {
        btn.setFont(btnFont);
        btn.setBackground(new Color(255,204,0)); 
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.addActionListener(this);
    }

    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == createBtn)
        {
            String email = emailFld.getText().trim();
            String name  = nameFld.getText().trim();
            String user  = userFld.getText().trim();
            String pass  = new String(passFld.getPassword());
            String cpass = new String(cpassFld.getPassword());

            if(email.isEmpty() || name.isEmpty() || user.isEmpty() ||
               pass.isEmpty() || cpass.isEmpty())
            {
                JOptionPane.showMessageDialog(this,"Fill all fields!");
                return;
            }

            if(!pass.equals(cpass))
            {
                JOptionPane.showMessageDialog(this,"Passwords do not match!");
                return;
            }

            saveUser(user, name, email, pass);
            JOptionPane.showMessageDialog(this,"User Added Successfully!");
            clearFields();
        }
        else if(ae.getSource() == backBtn)
        {
            dispose();
            new AdminDashboard();
        }
        else if(ae.getSource() == exitBtn)
        {
            System.exit(0);
        }
    }

    
    private void saveUser(String u, String n, String e, String p)
    {
        try
        {
            FileWriter fw = new FileWriter("Datas/users.txt", true);
            fw.write(u + "," + n + "," + e + "," + p + "\n");
            fw.close();
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this,"File error!");
        }
    }

    private void clearFields()
    {
        emailFld.setText("");
        nameFld.setText("");
        userFld.setText("");
        passFld.setText("");
        cpassFld.setText("");
    }
}
