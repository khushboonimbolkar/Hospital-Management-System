package hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;

public class Department extends JFrame {
    JLabel label1,label2;
    //create constructer.
    Department(){



        JPanel panel1=new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5,5,690,490);
        panel1.setBackground(new Color(90,156,163));
        add(panel1);

        label1=new JLabel("Departments : ");
        label1.setBounds(20,30,200,20);
        label1.setFont(new Font("Tahoma",Font.BOLD,15));
        label1.setForeground(Color.black);
        label1.setBackground(new Color(90,156,163));
        panel1.add(label1);


        label2=new JLabel("Phone Number : ");
        label2.setBounds(390,30,200,20);
        label2.setFont(new Font("Tahoma",Font.BOLD,15));
        label2.setForeground(Color.black);
        label2.setBackground(new Color(90,156,163));
        panel1.add(label2);


        JTable table=new JTable();
        table.setBounds(20,60,650,330);
        table.setBackground(new Color(90,156,163));
        table.setForeground(Color.black);
        table.setFont(new Font("Thoma",Font.BOLD,15));
        panel1.add(table);

        //table se data ko nikalenge or department par show karyenge.
        try{
            //create con object.
            Connect c=new Connect();
            String q="select * from Department";
            //jo bhi data table ka nikl ke ayega.
            ResultSet resultSet=c.statement.executeQuery(q);
            //resultset me data ake save ho jayega
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
            //data table pr visible hoga.
        }catch(Exception e){
            e.printStackTrace();
        }


        JButton button1=new JButton("Back");
        button1.setBounds(400,410,100,30);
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
        setSize(700,500);
        setLocation(350,250);
        setVisible(true);
    }

    private void setLocation() {
    }

    public static void main(String[] args) {
        //call constructer.
       new Department();
    }
}
