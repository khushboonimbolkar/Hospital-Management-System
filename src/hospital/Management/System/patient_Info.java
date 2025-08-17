package hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class patient_Info extends JFrame implements ActionListener {
     patient_Info(){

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

         JLabel l1=new JLabel("ID : ");
         l1.setBounds(31,12,100,14);
         l1.setFont(new Font("Tahoma",Font.BOLD,14));
         panel1.add(l1);

         JLabel l2=new JLabel("Number : ");
         l2.setBounds(130,12,100,14);
         l2.setFont(new Font("Tahoma",Font.BOLD,14));
         panel1.add(l2);

         JLabel l3=new JLabel("Name : ");
         l3.setBounds(230,12,100,14);
         l3.setFont(new Font("Tahoma",Font.BOLD,14));
         panel1.add(l3);

         JLabel l4=new JLabel("Gender : ");
         l4.setBounds(340,12,100,14);
         l4.setFont(new Font("Tahoma",Font.BOLD,14));
         panel1.add(l4);

         JLabel l5=new JLabel("Disease : ");
         l5.setBounds(455,12,100,14);
         l5.setFont(new Font("Tahoma",Font.BOLD,14));
         panel1.add(l5);

         JLabel l6=new JLabel("Room No : ");
         l6.setBounds(570,12,100,14);
         l6.setFont(new Font("Tahoma",Font.BOLD,14));
         panel1.add(l6);

         JLabel l7=new JLabel("Time : ");
         l7.setBounds(690,12,100,14);
         l7.setFont(new Font("Tahoma",Font.BOLD,14));
         panel1.add(l7);

         JLabel l8=new JLabel("Deposite : ");
         l8.setBounds(765,12,100,14);
         l8.setFont(new Font("Tahoma",Font.BOLD,14));
         panel1.add(l8);

         try{
             Connect c=new Connect();//create conection
             String q="select * from new_Patient";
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
    //main funtion
    public static void main(String[] args) {
        //call constructer
        new patient_Info();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
