package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Mini extends JFrame implements ActionListener {
    String pin;
    JButton b1;
    Mini(String pin){
        this.pin=pin;





        JLabel label1 = new JLabel();
        label1.setBounds(20,140,400,200);
        add(label1);

        JLabel label2 = new JLabel("TechCoder A.V");
        label2.setFont(new Font("Arial",Font.BOLD,15));
        setBounds(150,20,400,20);
        add(label2);

        JLabel label3 = new JLabel("TechCoder A.V");
        //label3.setFont(new Font("Arial",Font.BOLD,15));
        label3.setBounds(20,80,300,20);
        add(label3);

        JLabel label4 = new JLabel("TechCoder A.V");
        //label2.setFont(new Font("Arial",Font.BOLD,15));
        label4.setBounds(150,400,300,20);
        add(label4);

        try {
            Conn c = new Conn();
            ResultSet rst = c.statement.executeQuery("select * from login where pin='"+pin+"'");
            while (rst.next()){
                label3.setText("Card Number: "+rst.getString("card_number").substring(0,4)+"XXXXXXXX"+rst.getString("card_number").substring(12));

            }
        }catch (Exception ex){
            ex.printStackTrace();
        }

        try {
            int balance=0;
            Conn c = new Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '"+pin+"'");
            while(resultSet.next()){
                label1.setText(label1.getText()+"<html>"+resultSet.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("amount")+"<br><br><html>");
                if (resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                } else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }

            label4.setText("Your Total Balance is Rs "+balance);


        }catch (Exception ex){
            ex.printStackTrace();
        }

        b1 = new JButton("EXIT");
        b1.setBounds(20,500,100,25);
        b1.addActionListener(this);
        b1.setBackground(Color.black);
        b1.setForeground(Color.white);
        add(b1);


        setSize(400,600);
        setLayout(null);
        getContentPane().setBackground(new Color(255,204,204));


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);


    }

    public static void main(String []args){
        new Mini("");

    }
}
