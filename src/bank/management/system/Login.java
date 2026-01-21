package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {   // extends jFrame
    JLabel labell1 , label2 , label3; // global variable
    JButton jButton1,jButton2,jButton3;
    JTextField textField1;
    JPasswordField passwordField2;
    Login(){   // default constructor
        super("Bank Management System");

        //Bank icon image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350,10,100,100); // image hai vo frame per kha visible hogi
        add(image);



        //card image
        ImageIcon c1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image c2 = c1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon c3 = new ImageIcon(c2);
        JLabel img = new JLabel(c3);
        img.setBounds(630,358,100,100); // image hai vo frame per kha visible hogi
        add(img);



        // text ko frame show kara na using JLabel // Welcome label
        labell1 = new JLabel("Welcome TO Bank");
       labell1.setForeground(Color.WHITE); // iss label ka color set kare sakte hai
        labell1.setFont(new Font("SansSerif",Font.BOLD,36));
        labell1.setBounds(230,125,450,40); //frame sai shift hua hai screen ke according nhi hai
        add(labell1);

        // card label
        label2 = new JLabel("Card No:");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("SansSerif",Font.BOLD,28));
        label2.setBounds(150,190,375,30);
        add(label2);

        //card-textField
        textField1 = new JTextField(15);
        textField1.setBounds(325,190,230,30);
        textField1.setFont(new Font("Arial",Font.BOLD,14));
        add(textField1);

        //pin
        label3 = new JLabel("PIN:");
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("SansSerif",Font.BOLD,28));
        label3.setBounds(150,250,375,30);
        add(label3);

        //pin-passwordfield
        passwordField2=new JPasswordField(15);
        passwordField2.setBounds(325,250,230,30);
        passwordField2.setFont(new Font("Arial",Font.BOLD,14));
        add(passwordField2);

        //button1
        jButton1 = new JButton("SIGN IN");
        jButton1.setFont(new Font("Arial",Font.BOLD,14));
        jButton1.setForeground(Color.WHITE);
        jButton1.setBackground(Color.black);
        jButton1.setBounds(300,300,100,30);
        jButton1.addActionListener(this);
        add(jButton1);

        //button2
        jButton2=new JButton("CLEAR");
        jButton2.setFont(new Font("Arial",Font.BOLD,14));
        jButton2.setForeground(Color.WHITE);
        jButton2.setBackground(Color.black);
        jButton2.setBounds(430,300,100,30);
        jButton2.addActionListener(this);
        add(jButton2);

        //button3
        jButton3=new JButton("SIGN UP");
        jButton3.setFont(new Font("Arial",Font.BOLD,14));
        jButton3.setForeground(Color.WHITE);
        jButton3.setBackground(Color.black);
        jButton3.setBounds(300,350,230,30);
        jButton3.addActionListener(this);
        add(jButton3);







        //background image
        ImageIcon b1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));  //image ko load kiya hai uske url sai
        Image b2 = b1.getImage().getScaledInstance(850,480, Image.SCALE_DEFAULT); //according to frame size set kiya hai
        ImageIcon b3 = new ImageIcon(b2);
        JLabel bimg = new JLabel(b3);// direct image visible nhi ho ti isliye JLable ko use liya hai
        bimg.setBounds(0,0,850,480); // image hai vo frame per kha visible hogi
        add(bimg);




        setLayout(null);
        setUndecorated(true);
        setSize(850,480);  // set  the given frame size
        setLocation(450,200); //means the frame shift in the center x means shift from l to r and y means t to b
        setVisible(true);  // means show the frame as per given size width and height


    }

    //kise button per click hua hai tho vo aakar action event mai store ho jya ga

    @Override
    public void actionPerformed(ActionEvent e) {  // is ke ko pata hai ki konse button per click hua hai
        try {
            if (e.getSource() == jButton1) {  // means e apne ko batya ge kis button per click hua hai name nhi batya ga yeh
                Conn c1 = new Conn();
                String cardNo=textField1.getText();
                String pin = passwordField2.getText();
                String q = "select * from login where card_number='"+cardNo+"' and pin = '"+pin+"'";
                ResultSet resultSet = c1.statement.executeQuery(q);
                if(resultSet.next()){
                    setVisible(false);
                    new Main_class(pin);
                }else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                }

            } else if (e.getSource() == jButton2) {
                textField1.setText("");
                passwordField2.setText("");

            } else if (e.getSource() == jButton3) {
                new SIgnUp();
                setVisible(false);

            }
        }
        catch (Exception ex) {
                ex.printStackTrace();
        }

    }

    public static void main(String []args) {
        new Login();   // object

    }
}
