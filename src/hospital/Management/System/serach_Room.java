package hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.cert.X509Certificate;
import java.sql.ResultSet;

public class serach_Room extends JFrame implements ActionListener {
    Choice c1;
    JTable t1;
    //create constructer
    serach_Room(){
        JPanel panel =new JPanel();
        panel.setBounds(5,5,690,490);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        JLabel status=new JLabel("Search For Room");
        status.setBounds(250,11,186,31);
        status.setForeground(Color.white);
        status.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(status);

        JLabel status1=new JLabel("Status");
        status1.setBounds(70,73,70,20);
        status1.setForeground(Color.white);
        status1.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(status1);

        c1=new Choice();
        c1.setBounds(170,73,150,20);
        c1.add("Available");
        c1.add("Occupied");
        panel.add(c1);

        t1=new JTable();
        t1.setBounds(10,187,700,210);
        t1.setBackground(new Color(90,156,163));
        t1.setForeground(Color.white);
        panel.add(t1);

        //table me data ko set karana
        try{
            Connect c1=new Connect();
            String q="SELECT * FROM room";
            ResultSet resultSet=c1.statement.executeQuery(q);
            t1.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception ex){
            ex.printStackTrace();

        }

        JLabel RoomNo=new JLabel("Room Number : ");
        RoomNo.setBounds(10,150,150,20);
        RoomNo.setForeground(Color.white);
        RoomNo.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(RoomNo);

        JLabel RoomStatus=new JLabel("Room Status : ");
        RoomStatus.setBounds(170,150,150,20);
        RoomStatus.setForeground(Color.white);
        RoomStatus.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(RoomStatus);

        JLabel price=new JLabel("Price : ");
        price.setBounds(350,150,150,20);
        price.setForeground(Color.white);
        price.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(price);

        JLabel bedType=new JLabel("Bed Type : ");
        bedType.setBounds(520,150,150,20);
        bedType.setForeground(Color.white);
        bedType.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(bedType);

        JButton Search=new JButton("Search");
        Search.setBounds(200,420,120,25);
        Search.setBackground(Color.BLACK);
        Search.setForeground(Color.white);
        Search.setFont(new Font("Tahoma",Font.BOLD,14));
        Search.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q="SELECT * FROM Room WHERE Availabilty = '"+c1.getSelectedItem()+"'";
                try{
                    Connect c1=new Connect();
                    ResultSet resultSet=c1.statement.executeQuery(q);
                    t1.setModel(DbUtils.resultSetToTableModel(resultSet));
                }catch(Exception ex){
                    ex.printStackTrace();
                }

            }
        });
        panel.add(Search);

        JButton Back=new JButton("Back");
        Back.setBounds(400,420,120,25);
        Back.setBackground(Color.BLACK);
        Back.setForeground(Color.white);
        Back.setFont(new Font("Tahoma",Font.BOLD,14));
        Back.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(Back);












        setUndecorated(true);
        setSize(700,500);
        setLayout(null);
        setLocation(450,250);
        setVisible(true);
    }
    public static void main(String[] args) {
        //create object
        new serach_Room();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
