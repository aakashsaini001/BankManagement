package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.sql.Statement;

public class SIgnUp extends JFrame implements ActionListener {
    JRadioButton j1 ,j2 ,j3,j4,j5;
    JButton next;
    JTextField textName ,text_father_name,text_email,text_address,text_city,text_pin,text_state;
    JDateChooser dateChooser;
    Random random = new Random();
    long first_four=(random.nextLong() % 9000L) + 1000L;
    String first = " "+Math.abs(first_four);
    SIgnUp(){
        super("APPLICATION FORM");

        // img icon
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25,10,100,100); // image hai vo frame per kha visible hogi
        add(image);

        JLabel label1 = new JLabel("APPLICATION FORM NO :"+first);
        label1.setBounds(160,20,600,40);
        label1.setFont(new Font("Arial", Font.BOLD,38));
        add(label1);

        JLabel label2 = new JLabel("Page 1");
        label2.setFont(new Font("Arial",Font.BOLD,22));
        label2.setBounds(330,70,600,30);
        add(label2);

        JLabel label3 = new JLabel("Personal Details");
        label3.setFont(new Font("Arial",Font.BOLD,22));
        label3.setBounds(290,90,600,30);
        add(label3);

        JLabel labelname = new JLabel("Name :");
        labelname.setFont(new Font("Arial",Font.BOLD,20));
        labelname.setBounds(100,190,100,30);
        add(labelname);

        textName = new JTextField();
        textName.setFont(new Font("Arial",Font.BOLD,14));
        textName.setBounds(300,190,400,30);
        add(textName);

        JLabel label_father_name = new JLabel("Father's Name :");
        label_father_name.setFont(new Font("Arial",Font.BOLD,20));
        label_father_name.setBounds(100,240,200,30);
        add(label_father_name);

        text_father_name = new JTextField();
        text_father_name.setFont(new Font("Arial",Font.BOLD,14));
        text_father_name.setBounds(300,240,400,30);
        add(text_father_name);

        JLabel DOB = new JLabel("Date Of Birth");
        DOB.setFont(new Font("Arial",Font.BOLD,20));
        DOB.setBounds(100,340,200,30);
        add(DOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,340,400,30);
        add(dateChooser);

        JLabel label_gender = new JLabel("Gender :");
        label_gender.setBounds(100,290,200,30);
        label_gender.setFont(new Font("Arial",Font.BOLD,20));
        add(label_gender);

        j1 = new JRadioButton("Male");
        j1.setFont(new Font("Arial",Font.BOLD,14)); // font choose kren ke liye
        j1.setBackground(new Color(222,255,228));  // backgound color change krene ke liye
        j1.setBounds(300,290,60,30);
        add(j1);

        j2 = new JRadioButton("Female");
        j2.setFont(new Font("Arial",Font.BOLD,14));
        j2.setBackground(new Color(222,255,228));
        j2.setBounds(450,290,90,30);
        add(j2);

        ButtonGroup buttonGroup = new ButtonGroup(); // do btn ko group kare diya vo ek he select hoga
        buttonGroup.add(j1);
        buttonGroup.add(j2);

        JLabel labelEmail = new JLabel("Email Address :");
        labelEmail.setFont(new Font("Arial",Font.BOLD,20));
        labelEmail.setBounds(100,390,200,30);
        add(labelEmail);

        text_email = new JTextField();
        text_email.setFont(new Font("Arial",Font.BOLD,14));
        text_email.setBounds(300,390,400,30);
        add(text_email);

        JLabel label_merried_status = new JLabel("Married Status :");
        label_merried_status.setFont(new Font("Arial",Font.BOLD,20));
        label_merried_status.setBounds(100,440,200,30);
        add(label_merried_status);

        j3=new JRadioButton("Married");
        j3.setBackground(new Color(222,255,228));
        j3.setFont(new Font("Arial",Font.BOLD,14));
        j3.setBounds(300,440,100,30);
        add(j3);

        j4=new JRadioButton("Unmarried");
        j4.setBackground(new Color(222,255,228));
        j4.setFont(new Font("Arial",Font.BOLD,14));
        j4.setBounds(450,440,100,30);
        add(j4);

        j5=new JRadioButton("Others");
        j5.setBackground(new Color(222,255,228));
        j5.setFont(new Font("Arial",Font.BOLD,14));
        j5.setBounds(635,440,100,30);
        add(j5);

        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(j3);
        buttonGroup1.add(j4);
        buttonGroup1.add(j5);



        JLabel labelAddress = new JLabel("Address :");
        labelAddress.setFont(new Font("Arial",Font.BOLD,20));
        labelAddress.setBounds(100,490,200,30);
        add(labelAddress);

        text_address = new JTextField();
        text_address.setFont(new Font("Arial",Font.BOLD,14));
        text_address.setBounds(300,490,400,30);
        add(text_address);

        JLabel labelCity = new JLabel("City :");
        labelCity.setFont(new Font("Arial",Font.BOLD,20));
        labelCity.setBounds(100,540,200,30);
        add(labelCity);

        text_city = new JTextField();
        text_city.setFont(new Font("Arial",Font.BOLD,14));
        text_city.setBounds(300,540,400,30);
        add(text_city);

        JLabel labelPin = new JLabel("Pin Code :");
        labelPin.setFont(new Font("Arial",Font.BOLD,20));
        labelPin.setBounds(100,590,200,30);
        add(labelPin);

        text_pin = new JTextField();
        text_pin.setFont(new Font("Arial",Font.BOLD,14));
        text_pin.setBounds(300,590,400,30);
        add(text_pin);

        JLabel labelState = new JLabel("State :");
        labelState.setFont(new Font("Arial",Font.BOLD,20));
        labelState.setBounds(100,640,200,30);
        add(labelState);

        text_state = new JTextField();
        text_state.setFont(new Font("Arial",Font.BOLD,14));
        text_state.setBounds(300,640,400,30);
        add(text_state);

        next = new JButton("Next");
        next.setBounds(620,710,80,30);
        next.setFont(new Font("Arial",Font.BOLD,14));
        next.setBackground(Color.black);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(new Color(222,255,228));
        setLayout(null);
        setSize(850,800);
        setLocation(360,40);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // jho data diya the user ne apn ko usko apn ne variable mai store kara liya hai
        String formNo = first;
        String name = textName.getText();
        String fatherName = text_father_name.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(j1.isSelected()){
            gender="Male";
        }else if(j2.isSelected()){
            gender="Female";
        }
        String email=text_email.getText();
        String marriedStatus=null;
        if(j3.isSelected()){
            marriedStatus="Married";
        }else if(j4.isSelected()){
            marriedStatus="Unmarried";
        }else if(j5.isSelected()){
            marriedStatus="Others";
        }
        String address=text_address.getText();
        String city = text_city.getText();
        String pin = text_pin.getText();
        String state = text_state.getText();

        try{
            if(textName.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Fill all the fields");
            }else{
                Conn con1 = new Conn(); // connection class ka object
                String q = "insert into signUp values('"+formNo+"','"+name+"','"+fatherName+"','"+dob+"','"+gender+"','"+email+"','"+marriedStatus+"','"+address+"','"+city+"','"+pin+"','"+state+"')";
                con1.statement.executeUpdate(q);
                new SignUp2(formNo);
                setVisible(false);


            }

        }catch(Exception E){
            E.printStackTrace();
        }


    }

    public static void main(String []args) {
        new SIgnUp();

    }
}
