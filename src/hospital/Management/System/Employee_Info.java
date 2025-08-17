package hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;

public class Employee_Info extends JFrame {
  JTable table;
    //create constructer.
    Employee_Info(){

        JPanel panel1=new JPanel();
        panel1.setBounds(5,5,990,590);
        panel1.setLayout(null);
        panel1.setBackground(new Color(109,164,170));
        panel1.setLayout(null);
        add(panel1);

        JLabel Name=new JLabel("Name : ");
        Name.setBounds(20,10,70,20);
        Name.setFont(new Font("TAhoma",Font.BOLD,14));
        panel1.add(Name);

        JLabel Age=new JLabel("Age : ");
        Age.setBounds(170,10,70,20);
        Age.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(Age);

        JLabel Phone=new JLabel("Phone No : ");
        Phone.setBounds(335,10,100,20);
        Phone.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(Phone);

        JLabel Salary=new JLabel("Salary : ");
        Salary.setBounds(490,10,100,20);
        Salary.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(Salary);

        JLabel Email=new JLabel("Email : ");
        Email.setBounds(660,10,100,20);
        Email.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(Email);

        JLabel adhar=new JLabel("Adhar No : ");
        adhar.setBounds(840,10,100,20);
        adhar.setFont(new Font("Tahoma",Font.BOLD,14));
        panel1.add(adhar);


        JButton b1=new JButton("BACK");
        b1.setBounds(350,500,120,30);
        b1.setBackground(Color.black);
        b1.setForeground(Color.white);
        b1.setFont(new Font("Tahoma",Font.BOLD,14));
        b1.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel1.add(b1);


        JTable table=new JTable();
        table.setBounds(10,55,980,450);
        table.setBackground(new Color(109,164,170));
        panel1.add(table);
        try{
            Connect c=new Connect();//connection between SQL and java code
            String q="select * from Employ_Info";
            ResultSet resultSet=c.statement.executeQuery(q);//retrive data from Database
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception ex){
            ex.printStackTrace();

        }


        setUndecorated(true);
        setLocation(200,200);
        setSize(1000,600);
        setLayout(null);
        setVisible(true);

    }


    public static void main(String[] args) {
        //call constructer
      new Employee_Info();
    }
}
