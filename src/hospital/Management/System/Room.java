package hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame implements ActionListener {
    JLabel label1,label2,label3,label4;
    JButton b1,b2;
    //declare globally Jtable
    JTable table;
    //create constructer
    Room(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,890,540);
        setSize(900,550);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);


        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("hospitalIcon\\roomm.png"));
        Image image=imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel label1=new JLabel(imageIcon1);
        label1.setBounds(600,200,200,200);
        panel.add(label1);


        table=new JTable();
        table.setBounds(10,50,500,400);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma",Font.PLAIN,15));
        table.setForeground(Color.black);
        panel.add(table);

        try{
            //This connecton get the data from the Database new_pationt table.
            Connect c=new Connect();
            String q="select * from room";
            //* this Query is for get table.
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));




        }catch (Exception e){
            e.printStackTrace();
        }


        label1=new JLabel("Room No ");
        label1.setBounds(13,15,100,30);
        label1.setBackground(new Color(90,156,163));
        label1.setFont(new Font("Tahoma",Font.BOLD,15));
        panel.add(label1);


        label2=new JLabel("Avalability ");
        label2.setBounds(133,15,100,30);
        label2.setBackground(new Color(90,156,163));
        label2.setFont(new Font("Tahoma",Font.BOLD,15));
        label2.setForeground(Color.black);
        panel.add(label2);


        label3=new JLabel("Price");
        label3.setBounds(260,15,100,30);
        label3.setBackground(new Color(90,156,163));
        label3.setFont(new Font("Tahoma",Font.BOLD,15));
        label3.setForeground(Color.black);
        panel.add(label3);


        label4=new JLabel("Bed");
        label4.setBounds(385,15,100,30);
        label4.setBackground(new Color(90,156,163));
        label4.setFont(new Font("Tahoma",Font.BOLD,15));
        label4.setForeground(Color.black);
        panel.add(label4);


        b1=new JButton("Back : ");
        b1.setBounds(200,450,120,30);
        b1.setBackground(Color.black);
        b1.setForeground(Color.white);
        b1.setFont(new Font("Tahoma",Font.BOLD,15));
        b1.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(b1);

        setUndecorated(true);
        setSize(900,550);
        setLayout(null);
        setLocation(300,230);
        setVisible(true);
    }
    public static void main(String[] args) {
      new Room();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
