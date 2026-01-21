package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class FastClass extends JFrame implements ActionListener {
    JButton j1,j2,j3,j4,j5,j6,j7;
    String pin;
    FastClass(String pin){
        this.pin=pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3 =new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        JLabel label = new JLabel("SELECT WITHDRAWL AMOUNT");
        label.setBounds(445,180,700,35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial",Font.BOLD,23));
        l3.add(label);

        j1 = new JButton("Rs. 100");
        j1.setBackground(new Color(65,125,128));
        j1.setForeground(Color.white);
        j1.setBounds(410,270,150,35);
        j1.addActionListener(this);
        l3.add(j1);

        j2 = new JButton("Rs. 500");
        j2.setBackground(new Color(65,125,128));
        j2.setForeground(Color.white);
        j2.setBounds(700,270,150,35);
        j2.addActionListener(this);
        l3.add(j2);

        j3 = new JButton("Rs. 1000");
        j3.setBackground(new Color(65,125,128));
        j3.setForeground(Color.white);
        j3.setBounds(410,320,150,35);
        j3.addActionListener(this);
        l3.add(j3);

        j4 = new JButton("Rs. 2000");
        j4.setBackground(new Color(65,125,128));
        j4.setForeground(Color.white);
        j4.setBounds(700,320,150,35);
        j4.addActionListener(this);
        l3.add(j4);

        j5 = new JButton("Rs. 5000");
        j5.setBackground(new Color(65,125,128));
        j5.setForeground(Color.white);
        j5.setBounds(410,370,150,35);
        j5.addActionListener(this);
        l3.add(j5);

        j6 = new JButton("Rs. 10000");
        j6.setBackground(new Color(65,125,128));
        j6.setForeground(Color.white);
        j6.setBounds(700,370,150,35);
        j6.addActionListener(this);
        l3.add(j6);

        j7 = new JButton("BACK");
        j7.setBackground(new Color(65,125,128));
        j7.setForeground(Color.white);
        j7.setBounds(700,420,150,35);
        j7.addActionListener(this);
        l3.add(j7);

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==j7){
            setVisible(false);
            new Main_class(pin);
        }

        String amount = ((JButton)e.getSource()).getText().substring(4);
        Conn c = new Conn();
        Date date = new Date();
        try{
            ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '"+pin+"'");
            int balance=0;
            while(resultSet.next()){
                if (resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                } else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }String num="17";

            if(e.getSource()!= j7 && balance<Integer.parseInt(amount) ){
                JOptionPane.showMessageDialog(null,"Insuffient Balance");
                return;
            }

            c.statement.executeUpdate("insert into bank values('" + pin + "','" + date + "','Withdrawl','" + amount + "')");
            JOptionPane.showMessageDialog(null, "Rs. " + amount + "Debited Successfully");

        }catch(Exception ex){
            ex.printStackTrace();
        }

        setVisible(false);
        new Main_class(pin);

    }

    public static void main(String []args){
        new FastClass("");
    }
}
