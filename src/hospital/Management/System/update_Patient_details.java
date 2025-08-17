package hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class update_Patient_details extends JFrame implements ActionListener {
    //create constructer
    update_Patient_details(){
        JPanel panel =new JPanel();
        panel.setBounds(5,5,940,490);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("hospitalIcon\\updated.png"));
        Image image=imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel l1=new JLabel(imageIcon1);
        l1.setBounds(500,60,300,300);
        panel.add(l1);

        JLabel l2=new JLabel("Update Patient Details");
        l2.setBounds(124,11,300,25);
        l2.setFont(new Font("Tahoma",Font.BOLD,20));
        l2.setForeground(Color.white);
        panel.add(l2);

        JLabel l3=new JLabel("Name : ");
        l3.setBounds(25,88,60,14);
        l3.setFont(new Font("Tahoma",Font.PLAIN,14));
        l3.setForeground(Color.white);
        panel.add(l3);

        Choice c1=new Choice();
        c1.setBounds(210,85,200,25);
        panel.add(c1);

        //choice me data data leke ayenge
        try{
            Connect c2=new Connect();
            ResultSet resultSet=c2.statement.executeQuery("SELECT * FROM new_Patient");
            while(resultSet.next()){
                c1.addItem(resultSet.getString("Name"));


            }
        }catch (Exception ex){
            ex.printStackTrace();
        }

        JLabel l4=new JLabel("Room Number : ");
        l4.setBounds(25,129,100,14);
        l4.setFont(new Font("Tahoma",Font.PLAIN,14));
        l4.setForeground(Color.white);
        panel.add(l4);

        JTextField tR=new JTextField();
        tR.setBounds(210,129,200,20);
        tR.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(tR);

        JLabel l5=new JLabel("In-Time : ");
        l5.setBounds(25,174,100,14);
        l5.setFont(new Font("Tahoma",Font.PLAIN,14));
        l5.setForeground(Color.white);
        panel.add(l5);

        JTextField inTime=new JTextField();
        inTime.setBounds(210,174,200,20);
        inTime.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(inTime);

        JLabel l6=new JLabel("Amount Paid Rs. : ");
        l6.setBounds(25,216,150,14);
        l6.setFont(new Font("Tahoma",Font.PLAIN,14));
        l6.setForeground(Color.white);
        panel.add(l6);

        JTextField amount=new JTextField();
        amount.setBounds(210,216,200,20);
        amount.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(amount);

        JLabel l7=new JLabel("Panding Rs. : ");
        l7.setBounds(25,261,100,14);
        l7.setFont(new Font("Tahoma",Font.PLAIN,14));
        l7.setForeground(Color.white);
        panel.add(l7);

        JTextField Panding=new JTextField();
        Panding.setBounds(210,261,200,20);
        Panding.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(Panding);

        JButton b1=new JButton("Check");
        b1.setBounds(281,378,89,23);
        b1.setBackground(Color.black);
        b1.setForeground(Color.white);
        b1.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id=c1.getSelectedItem().toString();
                String q="SELECT * FROM new_Patient where Name='"+id+"'";
                try{
                    Connect c3=new Connect();
                    ResultSet resultSet1=c3.statement.executeQuery(q);
                    while(resultSet1.next()){
                        tR.setText(resultSet1.getString("Room_Number"));
                        inTime.setText(resultSet1.getString("Time"));
                        amount.setText(resultSet1.getString("Deposite"));
                    }
                    ResultSet resultSet2=c3.statement.executeQuery("SELECT * FROM Room WHERE room_no ='"+tR.getText().trim()+"'");
                    while(resultSet2.next()){
                        String Price=resultSet2.getString("Price");
                        int amountPaid=Integer.parseInt(Price)-Integer.parseInt(amount.getText());
                        Panding.setText(""+amountPaid);
                    }
                }catch (Exception ex){
                    ex.printStackTrace();
                }

            }
        }
        );
        panel.add(b1);


        JButton b2=new JButton("Update");
        b2.setBounds(56,378,89,23);
        b2.setBackground(Color.black);
        b2.setForeground(Color.white);
        b2.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Connect c4=new Connect();
                    String q1=c1.getSelectedItem().toString();
                    String room=tR.getText();
                    String time=inTime.getText();
                    String amountText=amount.getText();
                    c4.statement.executeUpdate("UPDATE new_patient SET Room_Number = '"+room+"',Time = '"+time+"',Deposite = '"+amountText+"' WHERE name = '"+q1+"'");
                    JOptionPane.showMessageDialog(null,"Patient details Updated Successfully");
                    setVisible(false);


                }catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null,"Erorr : "+ex.getMessage());
                }

            }
        });
        panel.add(b2);

        JButton b3=new JButton("Back");
        b3.setBounds(168,378,89,23);
        b3.setBackground(Color.black);
        b3.setForeground(Color.white);
        panel.add(b3);
        b3.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });







        setUndecorated(true);
        setSize(950,500);
        setLayout(null);
        setLocation(400,250);
        setVisible(true);


    }
    public static void main(String[] args) {
        //create object
        new update_Patient_details();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
