package hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class new_Patient extends JFrame implements ActionListener {
    JComboBox<String> comboBox1;
    JTextField textFieldNumber,textFieldName,textFieldDisease,textFieldDeposite;
    JRadioButton r1,r2;
    Choice c1;
    JLabel date;
    JButton b1,b2;
    //create constructer
    new_Patient(){

        JPanel panle=new JPanel();
        panle.setBounds(5,5,840,540);
        panle.setLayout(null);
        panle.setBackground(new Color(90,156,163));
        add(panle);


       ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("hospitalIcon\\patient.png"));
       Image image=imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
       ImageIcon imageIcon1=new ImageIcon(image);
       JLabel label1=new JLabel(imageIcon1);
       label1.setBounds(550,150,200,200);
       panle.add(label1);


       JLabel labelName =new JLabel("NEW PATIENT FORM ");
       labelName.setBounds(118,11,260,53);
       labelName.setForeground(Color.black);
       labelName.setFont(new Font("Times New Roman",Font.BOLD,20));
       panle.add(labelName);


       JLabel labelID=new JLabel("ID : ");
       labelID.setBounds(35,76,250,24);
       labelID.setForeground(Color.black);
       labelID.setFont(new Font("Times New Roman",Font.BOLD,18));
       panle.add(labelID);


       comboBox1= new JComboBox<>(new String[] {"Adhar Card","Voter Id","Driving License","Pan Card"});
       comboBox1.setBounds(271,76,200,20);
       comboBox1.setBackground(new Color(3,45,48));
       comboBox1.setForeground(Color.white);
       comboBox1.setFont(new Font("Times New Roman",Font.BOLD,14));
       panle.add(comboBox1);


        JLabel labelNumber=new JLabel("Number : ");
        labelNumber.setBounds(35,111,250,24);
        labelNumber.setForeground(Color.black);
        labelNumber.setFont(new Font("Times New Roman",Font.BOLD,18));
        panle.add(labelNumber);


        textFieldNumber=new JTextField();
        textFieldNumber.setBounds(271,111,200,20);
        textFieldNumber.setBackground(new Color(3,45,48));
        textFieldNumber.setForeground(Color.white);
        textFieldNumber.setFont(new Font("Times New Roman",Font.BOLD,14));
        panle.add(textFieldNumber);


        JLabel labelName1=new JLabel("Name : ");
        labelName1.setBounds(35,151,250,24);
        labelName1.setForeground(Color.black);
        labelName1.setFont(new Font("Times New Roman",Font.BOLD,18));
        panle.add(labelName1);


        textFieldName=new JTextField();
        textFieldName.setBounds(271,151,200,20);
        panle.add(textFieldName);


        JLabel labelGender=new JLabel("Gender : ");
        labelGender.setBounds(35, 191, 250, 24); // Wider and taller
        labelGender.setFont(new Font("Times New Roman",Font.BOLD,18));
        labelGender.setForeground(Color.black);
        panle.add(labelGender);


        r1=new JRadioButton("Male");
        r1.setFont(new Font("Tahoma",Font.BOLD,14));
        r1.setForeground(Color.black);
        r1.setBounds(271,191,80,30);
        r1.setBackground(new Color(90,156,163));
        panle.add(r1);


        r2=new JRadioButton("Female");
        r2.setFont(new Font("Tahoma",Font.BOLD,14));
        r2.setBackground(new Color(90,156,163));
        r2.setForeground(Color.black);
        r2.setBounds(350,191,80,30);
        panle.add(r2);


        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        JLabel labelDisese=new JLabel("Disease : ");
        labelDisese.setBounds(35,230,250,24);
        labelDisese.setForeground(Color.black);
        labelDisese.setFont(new Font("Times New Roamn",Font.BOLD,18));
        panle.add(labelDisese);


        textFieldDisease=new JTextField();
        textFieldDisease.setBounds(271,230,200,20);
        panle.add(textFieldDisease);


        JLabel labelRoom=new JLabel("Room : ");
        labelRoom.setBounds(35,274,200,24);
        labelRoom.setForeground(Color.black);
        labelRoom.setFont(new Font("Times New Roman",Font.BOLD,18));
        panle.add(labelRoom);

        c1=new Choice();
        //database me se data nikalna padega.
        try{
            Connect c=new Connect();
            ResultSet resultSet=c.statement.executeQuery("select * from Room");
            while(resultSet.next()){
                c1.add(resultSet.getString("room_no"));

            }
        }catch (Exception e){
            e.printStackTrace();
        }

        c1.setBounds(275,274,200,25);
        c1.setFont(new Font("Tahoma",Font.PLAIN,14));
        c1.setBackground(new Color(3,45,48));
        c1.setForeground(Color.white);
        panle.add(c1);

        //Room Choice
        JLabel labelDate=new JLabel("Date : ");
        labelDate.setBounds(35,316,250,24);
        labelDate.setForeground(Color.black);
        labelDate.setFont(new Font("Times New Roman",Font.BOLD,18));
        panle.add(labelDate);


        Date date1=new Date();
        date=new JLabel(""+date1);
        date.setBounds(271,316,250,14);
        date.setForeground(Color.white);
        date.setFont(new Font("Tahoma",Font.BOLD,14));
        panle.add(date);


        JLabel labelDeposite=new JLabel("Deposite : ");
        labelDeposite.setBounds(35,359,250,20);
        labelDeposite.setForeground(Color.black);
        labelDeposite.setFont(new Font("Tahoma",Font.BOLD,14));
        panle.add(labelDeposite);


        textFieldDeposite=new JTextField();
        textFieldDeposite.setBounds(271,359,200,20);
        panle.add(textFieldDeposite);


        b1=new JButton(" ADD : ");
        b1.setBounds(150,430,120,30);
        b1.setForeground(Color.white);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        panle.add(b1);


        b2=new JButton("Back : ");
        b2.setBounds(300,430,120,30);
        b2.setForeground(Color.white);
        b2.setBackground(Color.black);
        b2.addActionListener(this);
        panle.add(b2);

        setLayout(null);
        setLocation(300,250);
        setUndecorated(true);
        setSize(850,550);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    if(e.getSource()==b1){
        Connect c=new Connect();
        JTextField textGender = new JTextField();
        if ( r1.isSelected()) {
            textGender.setText("Male");
        } else if (r2.isSelected()) {
            textGender.setText("Female");
        }

        //khali String lenge.

        //insert data into String.
        String s1=(String) comboBox1.getSelectedItem();
        String s2=textFieldNumber.getText();
        String s3=textFieldName.getText();
        String s4 = textGender.getText();
        String s5=textFieldDisease.getText();
        String s6=c1.getSelectedItem().toString();
        String s7=date.getText();
        String s8=textFieldDeposite.getText();
       try{
           String q = "INSERT INTO new_Patient VALUES ('" + s1 + "','" + s2 + "','" + s3 + "','" + s4 + "','" + s5 + "','" + s6 + "','" + s7 + "','" + s8 + "')";
           String q1="update room set Availabilty ='Occupied' where room_no = "+s6;
          c.statement.executeUpdate(q);
          c.statement.executeUpdate(q1);
          JOptionPane.showMessageDialog(null,"Patient Added Successfully ");
          setVisible(false);
       }catch (Exception ex){
           ex.printStackTrace();
       }

    }
    else if(e.getSource()==b2){
        setVisible(false);

    }
    }

    public static void main(String[] args) {
     //create object.
     new new_Patient();

    }


}
