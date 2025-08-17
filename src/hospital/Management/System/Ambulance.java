package hospital.Management.System;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulance extends JFrame implements ActionListener {
    //create constructer
    Ambulance(){
        //create panel
        JPanel panel1=new JPanel();
        panel1.setBounds(5,5,890,590);
        panel1.setBackground(new Color(90,156,163));
        panel1.setLayout(null);
        add(panel1);

        JTable table=new JTable();
        table.setBounds(10,55,890,450);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel1.add(table);

        JLabel l1=new JLabel("Name : ");
        l1.setBounds(31,12,100,14);
        l1.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(l1);

        JLabel l2=new JLabel("Gender : ");
        l2.setBounds(190,12,100,14);
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(l2);

        JLabel l3=new JLabel("Car Name : ");
        l3.setBounds(370,12,100,14);
        l3.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(l3);

        JLabel l4=new JLabel("Available : ");
        l4.setBounds(550,12,100,14);
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(l4);

        JLabel l5=new JLabel("Loaction : ");
        l5.setBounds(725,12,100,14);
        l5.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(l5);


        try{
            Connect c=new Connect();//create conection
            String q="select * from Ambulance ";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }

        JButton button1=new JButton("Back");
        button1.setBounds(450,510,100,30);
        button1.setFont(new Font("Tahoma",Font.BOLD,15));
        button1.setForeground(Color.white);
        button1.setBackground(Color.black);
        button1.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel1.add(button1);


        setUndecorated(true);
        setLayout(null);
        setLocation(325,200);
        setSize(900,600);
        setVisible(true);

    }
    public static void main(String[] args) {
        //create object.
        new Ambulance();

    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
