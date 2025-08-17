package hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JLabel labelName,labelPass,label;
    JTextField textField ;
    JPasswordField passwordField;
    JButton button1,button2;
    //create constructer.
    Login(){

        labelName=new JLabel("UserName : ");
        labelName.setBounds(40,20,100,30);
        labelName.setFont(new Font("Tahoma",Font.BOLD,15));
        labelName.setForeground(Color.black);
        add(labelName);

        labelPass=new JLabel("Password : ");
        labelPass.setBounds(40,60,100,30);
        labelPass.setFont(new Font("Tahoma",Font.BOLD,15));
        labelPass.setForeground(Color.black);
        add(labelPass);

        textField=new JTextField();
        textField.setBounds(150,20,150,30);
        textField.setFont(new Font("Tahoma",Font.PLAIN,15));
        textField.setForeground(Color.black);
        textField.setBackground(new Color(255,179,0));
        add(textField);

        passwordField=new JPasswordField("");
        passwordField.setBounds(150,60,150,30);
        passwordField.setFont(new Font("Tahoma",Font.PLAIN,15));
        passwordField.setForeground(Color.black);
        passwordField.setBackground(new Color(255,179,0));
        add(passwordField);


        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("hospitalIcon\\login.png"));
        Image i1=imageIcon.getImage().getScaledInstance(500,500,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(i1);
        label=new JLabel(imageIcon1);
        label.setBounds(320,-30,400,300);
        add(label);


        button1=new JButton("Login");
        button1.setBounds(40,140,120,30);
        button1.setFont(new Font("Tahoma",Font.BOLD,15));
        button1.setBackground(Color.black);
        button1.setForeground(Color.white);
        button1.addActionListener(this);
        add(button1);


        button2=new JButton("Cancel");
        button2.setBounds(180,140,120,30);
        button2.setFont(new Font("Tahoma",Font.BOLD,15));
        button2.setBackground(Color.black);
        button2.setForeground(Color.white);
        add(button2);


        getContentPane().setBackground(new Color(109,164,170));
        setLocation(400,270);
        setSize(750,300);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==button1){
       try{
        Connect c=new Connect();
        String user=textField.getText();
        String pass=passwordField.getText();
        String q="select * from Login where ID='"+user+"' and pwd='"+pass+"'";
        ResultSet resultSet=c.statement.executeQuery(q);
        if(resultSet.next()){
            new Reception();
            setVisible(false);
        }else{
            JOptionPane.showMessageDialog(null,"Invalid Username or Password : ");
        }
       }catch (Exception E){
           E.printStackTrace();

            }
        }else if(e.getSource()==button2){
           System.exit(10);
        }

    }

    public static void main(String args[]){
//call the constructer.
        new Login();

    }


}
