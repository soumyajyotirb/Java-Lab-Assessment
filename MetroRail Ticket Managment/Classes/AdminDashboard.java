package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame implements ActionListener
{
    Container c;
    JLabel imgLbl, titleLbl;
    JButton userInfoBtn, addUserBtn, backBtn;

    Font titleFont, btnFont;

    public AdminDashboard()
    {
        setTitle("Admin Dashboard");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        c = getContentPane();
        c.setLayout(null);
        c.setBackground(Color.WHITE);

        titleFont = new Font("Segoe UI Black", Font.BOLD, 36);
        btnFont   = new Font("Segoe UI SemiBold", Font.PLAIN, 20);

        
        ImageIcon img = new ImageIcon("Images/AdminDashboard.png"); 
        imgLbl = new JLabel(img);
        imgLbl.setBounds(0,0,650,720);
        c.add(imgLbl);

        
        titleLbl = new JLabel("Admin Dashboard");
        titleLbl.setBounds(750,40,400,50);
        titleLbl.setFont(titleFont);
        c.add(titleLbl);

        
        userInfoBtn = new JButton("User Information");
        userInfoBtn.setBounds(720,150,420,140);
        styleBtn(userInfoBtn);
        c.add(userInfoBtn);

        
        addUserBtn = new JButton("Add User");
        addUserBtn.setBounds(720,320,420,140);
        styleBtn(addUserBtn);
        c.add(addUserBtn);

        
        backBtn = new JButton("Back");
        backBtn.setBounds(720,500,420,60);
        styleBtn(backBtn);
        c.add(backBtn);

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
        if(ae.getSource() == userInfoBtn)
        {
            dispose();
            new UserData();   
        }
        else if(ae.getSource() == addUserBtn)
        {
            dispose();
            new AdminAddUser(); 
        }
        else if(ae.getSource() == backBtn)
        {
            dispose();
            new LoginPage();     
        }
    }
}
