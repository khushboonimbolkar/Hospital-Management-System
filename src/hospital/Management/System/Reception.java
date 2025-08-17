package hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Reception extends JFrame {
    JButton button1 ,button2,button3,button4,button5,button6,button7,button8,button9,button10;
    //create constructer.
    Reception(){

        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBounds(0,160,1525,670);
        panel.setBackground(new Color(109,164,170));
        add(panel);


        JPanel panel1=new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5,5,1525,150);
        panel1.setBackground(new Color(109,164,170));
        add(panel1);


        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("hospitalIcon\\dr.png"));
        Image Image=i1.getImage().getScaledInstance(250,250, java.awt.Image.SCALE_DEFAULT);
        ImageIcon i2=new ImageIcon(Image);
        JLabel label=new JLabel(i2);
        label.setBounds(1300,0,250,250);
        panel1.add(label);


        ImageIcon ii1=new ImageIcon(ClassLoader.getSystemResource("hospitalIcon\\amb.png"));
        Image image1=ii1.getImage().getScaledInstance(300,100,Image.SCALE_DEFAULT);
        ImageIcon ii2=new ImageIcon(image1);
        JLabel label1=new JLabel(ii2);
        label1.setBounds(1000,50,300,100);
        panel1.add(label1);


        button1=new JButton("Add New Patient ");
        button1.setBounds(30,15,200,30);
        button1.setBackground(new Color(246,215,118));
        button1.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new new_Patient();
            }
        });
        panel1.add(button1);


        button2=new JButton("Room : ");
        button2.setBounds(30,58,200,30);
        button2.setBackground(new Color(246,215,118));
        button2.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new Room();
            }
        });
        panel1.add(button2);


        button3=new JButton("Department : ");
        button3.setBounds(30,100,200,30);
        button3.setBackground(new Color(246,215,118));
        button3.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new Department();
            }
        });
        panel1.add(button3);


        button4=new JButton("All Employee Info : ");
        button4.setBounds(270,15,200,30);
        button4.setBackground(new Color(246,215,118));
        button4.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new Employee_Info();
            }
        });
        panel1.add(button4);


        button5=new JButton("Patient Info : ");
        button5.setBounds(270,58,200,30);
        button5.setBackground(new Color(246,215,118));
        button5.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new patient_Info();
            }
        });
        panel1.add(button5);


        button6=new JButton("Patient Discharg : ");
        button6.setBounds(270,100,200,30);
        button6.setBackground(new Color(246,215,118));
        button6.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new patient_Discharge();
            }
        });
        panel1.add(button6);


        button7=new JButton("Update Patient Details : ");
        button7.setBounds(510,15,200,30);
        button7.setBackground(new Color(246,215,118));
        button7.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new update_Patient_details();
            }
        });
        panel1.add(button7);


        button8=new JButton("hosital Ambulance : ");
        button8.setBounds(510,58,200,30);
        button8.setBackground(new Color(246,215,118));
        button8.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Ambulance();
            }
        });
        panel1.add(button8);


        button9=new JButton("Search Room : ");
        button9.setBounds(510,100,200,30);
        button9.setBackground(new Color(246,215,118));
        button9.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new serach_Room();
            }
        });
        panel1.add(button9);


        button10=new JButton("Logout : ");
        button10.setBounds(750,15,200,30);
        button10.setBackground(new Color(246,215,118));
        button10.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
                new Login();
            }
        });
        panel1.add(button10);






        setBackground(Color.white);
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);

    }
    public static void main(String[] args) {
    new Reception();
    }
}
