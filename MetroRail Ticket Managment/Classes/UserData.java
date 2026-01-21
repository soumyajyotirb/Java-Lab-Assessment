package Classes;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.io.*;

public class UserData extends JFrame implements ActionListener
{
    private Container c;
    private JLabel imgLbl, titleLbl;
    private JTable table;
    private DefaultTableModel model;
    private JScrollPane scroll;

    private JButton removeBtn, backBtn, exitBtn;

    private Font titleFont, tableFont, btnFont;

    
    private String[] column = { "Name", "User Name", "Email", "Password" };

    public UserData()
    {
        
        setTitle("User Information");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        c = getContentPane();
        c.setLayout(null);
        c.setBackground(Color.WHITE);

        titleFont = new Font("Segoe UI Black", Font.PLAIN, 32);
        tableFont = new Font("Segoe UI", Font.PLAIN, 16);
        btnFont   = new Font("Segoe UI SemiBold", Font.PLAIN, 18);

        
        ImageIcon img = new ImageIcon("Images/user.png"); 
        imgLbl = new JLabel(img);
        imgLbl.setBounds(0,0,600,720);
        c.add(imgLbl);

        
        titleLbl = new JLabel("All User Information");
        titleLbl.setBounds(650,30,500,40);
        titleLbl.setFont(titleFont);
        c.add(titleLbl);

        
        model = new DefaultTableModel();
        model.setColumnIdentifiers(column);

        table = new JTable(model);
        table.setFont(tableFont);
        table.setRowHeight(28);
        table.setSelectionBackground(new Color(138,197,255));

        scroll = new JScrollPane(table);
        scroll.setBounds(650,90,580,430);
        c.add(scroll);

        table.getColumnModel().getColumn(0).setPreferredWidth(140);
        table.getColumnModel().getColumn(1).setPreferredWidth(140);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(120);

        
        loadUserData();

        
        removeBtn = new JButton("Remove");
        removeBtn.setBounds(650,550,160,45);
        styleBtn(removeBtn);
        c.add(removeBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(835,550,160,45);
        styleBtn(backBtn);
        c.add(backBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(1020,550,160,45);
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


    private void loadUserData()
    {
        try
        {
            BufferedReader br = new BufferedReader(new FileReader("Datas/users.txt"));
            String line;

            while((line = br.readLine()) != null)
            {
                String[] data = line.split(",");

                
                if(data.length == 4)
                {
                    model.addRow(new Object[] {
                        data[3], 
                        data[0], 
                        data[2], 
                        data[1] 
                    });
                }
            }
            br.close();
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(this,"users.txt not found!");
        }
    }

    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == removeBtn)
        {
            int row = table.getSelectedRow();
            if(row == -1)
            {
                JOptionPane.showMessageDialog(this,"Select a user first!");
                return;
            }

            String username = model.getValueAt(row,1).toString();
            deleteUser(username);
            model.removeRow(row);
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

    
    private void deleteUser(String uname)
    {
        try
        {
            File input = new File("Datas/users.txt");
            File temp  = new File("Datas/temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(input));
            BufferedWriter bw = new BufferedWriter(new FileWriter(temp));

            String line;
            while((line = br.readLine()) != null)
            {
                if(!line.startsWith(uname + ","))
                {
                    bw.write(line);
                    bw.newLine();
                }
            }

            br.close();
            bw.close();

            input.delete();
            temp.renameTo(input);
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(this,"Delete failed!");
        }
    }
}
