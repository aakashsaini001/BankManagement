package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_class extends JFrame implements ActionListener {
    JButton j1,j2,j3,j4,j5,j6,j7;
    String pin;
    Main_class(String pin){
        this.pin=pin;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3 =new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        JLabel label = new JLabel("Please Select Your Transaction");
        label.setBounds(430,1800,700,35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial",Font.BOLD,28));
        l3.add(label);

        j1 = new JButton("Deposit");
        j1.setBackground(new Color(65,125,128));
        j1.setForeground(Color.white);
        j1.setBounds(410,270,150,35);
        j1.addActionListener(this);
        l3.add(j1);

        j2 = new JButton("Withdrawl");
        j2.setBackground(new Color(65,125,128));
        j2.setForeground(Color.white);
        j2.setBounds(700,270,150,35);
        j2.addActionListener(this);
        l3.add(j2);

        j3 = new JButton("Fast Cash");
        j3.setBackground(new Color(65,125,128));
        j3.setForeground(Color.white);
        j3.setBounds(410,320,150,35);
        j3.addActionListener(this);
        l3.add(j3);

        j4 = new JButton("Mini Statement");
        j4.setBackground(new Color(65,125,128));
        j4.setForeground(Color.white);
        j4.setBounds(700,320,150,35);
        j4.addActionListener(this);
        l3.add(j4);

        j5 = new JButton("Pin Change");
        j5.setBackground(new Color(65,125,128));
        j5.setForeground(Color.white);
        j5.setBounds(410,370,150,35);
        j5.addActionListener(this);
        l3.add(j5);

        j6 = new JButton("Balance Enquiry");
        j6.setBackground(new Color(65,125,128));
        j6.setForeground(Color.white);
        j6.setBounds(700,370,150,35);
        j6.addActionListener(this);
        l3.add(j6);

        j7 = new JButton("Exit");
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
        if(e.getSource()==j1){
            new Deposit(pin);
            setVisible(false);
        }else if(e.getSource()==j7){
            System.exit(0);

        }else if(e.getSource()==j2){
            new Withdrawl(pin);
            setVisible(false);
        }else if(e.getSource()==j6){
            new BalanceEnquiry(pin);
            setVisible(false);
        }else if(e.getSource()==j3){
            new FastClass(pin);
            setVisible(false);
        }else if(e.getSource()==j5){
            new Pin(pin);
            setVisible(false);
        }else if(e.getSource()==j4){
            new Mini(pin);
            setVisible(false);
        }


    }

    public static void main(String []args){
        new Main_class("");

    }
}
