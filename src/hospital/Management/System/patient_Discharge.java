package hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class patient_Discharge extends JFrame implements ActionListener {

    //create constructer
    patient_Discharge(){
        JPanel panel =new JPanel();
        panel.setBounds(5,5,790,390);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        JLabel l1=new JLabel("Check-Out");
        l1.setFont(new Font("Tahoma",Font.BOLD,15));
        l1.setBounds(100,20,150,20);
        l1.setForeground(Color.white);
        panel.add(l1);

        JLabel l2=new JLabel("Customer Id :");
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        l2.setBounds(30,80,150,20);
        l2.setForeground(Color.white);
        panel.add(l2);

        Choice choice=new Choice();
        choice.setBounds(200,80,150,25);
        panel.add(choice);

        try{
            Connect c1=new Connect();
            ResultSet resultSet=c1.statement.executeQuery("SELECT * FROM new_Patient");
            while(resultSet.next()){
                choice.add(resultSet.getString("number"));
            }

        }catch(Exception ex){
            ex.printStackTrace();
        }

        JLabel l3=new JLabel("Room Number :");
        l3.setFont(new Font("Tahoma",Font.BOLD,14));
        l3.setBounds(30,130,150,20);
        l3.setForeground(Color.white);
        panel.add(l3);

        JLabel RN=new JLabel();
        RN.setFont(new Font("Tahoma",Font.BOLD,14));
        RN.setBounds(200,130,150,20);
        RN.setForeground(Color.white);
        panel.add(RN);

        JLabel l4=new JLabel("In Time :");
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        l4.setBounds(30,180,100,20);
        l4.setForeground(Color.white);
        panel.add(l4);

        JLabel INTIME =new JLabel();
        INTIME.setFont(new Font("Tahoma",Font.BOLD,14));
        INTIME.setBounds(200,180,300,20);
        INTIME.setForeground(Color.white);
        panel.add(INTIME);

        JLabel l5=new JLabel("Out Time :");
        l5.setFont(new Font("Tahoma",Font.BOLD,14));
        l5.setBounds(30,230,150,20);
        l5.setForeground(Color.white);
        panel.add(l5);

        Date date=new Date();
        JLabel outTIME =new JLabel(""+date);
        outTIME.setFont(new Font("Tahoma",Font.BOLD,14));
        outTIME.setBounds(200,230,300,20);
        outTIME.setForeground(Color.white);
        panel.add(outTIME);

        JButton discharge=new JButton("Discharge");
        discharge.setBounds(30,300,120,30);
        discharge.setBackground(Color.black);
        discharge.setForeground(Color.white);
        discharge.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Connect c1 = new Connect();
                    c1.statement.executeUpdate("DELETE FROM new_Patient WHERE number = '" + choice.getSelectedItem() + "'");
                    c1.statement.executeUpdate("update Room set Availabilty = 'Available' WHERE room_no= '"+RN.getText()+"'");
                    JOptionPane.showMessageDialog(null,"Discharge Successfully");
                    setVisible(false);
                }catch (Exception ex){
                    ex.printStackTrace();
                }

                }
        });
        panel.add(discharge);

        JButton Check=new JButton("Check");
        Check.setBounds(170,300,120,30);
        Check.setBackground(Color.black);
        Check.setForeground(Color.white);
        Check.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Connect c1=new Connect();
                try{
                ResultSet resultSet=c1.statement.executeQuery("SELECT * FROM new_Patient  WHERE number ='"+choice.getSelectedItem()+"'");
                while (resultSet.next()){
                    RN.setText(resultSet.getString("Room_Number"));
                    INTIME.setText(resultSet.getString("Time"));

                }
                }catch (Exception ex){
                    ex.printStackTrace();
                }
            }
        });
        panel.add(Check);

        JButton Back=new JButton("Back");
        Back.setBounds(300,300,120,30);
        Back.setBackground(Color.black);
        Back.setForeground(Color.white);
        Back.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(Back);









        setUndecorated(true);
        setSize(800,400);
        setLayout(null);
        setLocation(400,250);
        setVisible(true);

    }
    public static void main(String[] args) {
        //create object.
     new patient_Discharge();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
