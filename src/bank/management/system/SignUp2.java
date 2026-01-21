package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignUp2 extends JFrame implements ActionListener {
    JButton next;
    JComboBox comboBox , comboBox2 , comboBox3 , comboBox4 , comboBox5;
    JTextField textPan , textAdhar;
    JRadioButton j1 , j2 , j3 , j4;
    String formNo;
    SignUp2(String formNo){
        super("APPLICATION FORM");
        // img icon
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150,5,100,100); // image hai vo frame per kha visible hogi
        add(image);

        this.formNo=formNo;
        JLabel label1 = new JLabel("page 2 :-");
        label1.setFont(new Font("Arial",Font.BOLD,22));
        label1.setBounds(300,30,600,40);
        add(label1);

        JLabel label2 = new JLabel("Additional Details");
        label2.setFont(new Font("Arial",Font.BOLD,22));
        label2.setBounds(300,60,600,40);
        add(label2);

        JLabel label3 = new JLabel("Religion : ");
        label3.setFont(new Font("Arial",Font.BOLD,18));
        label3.setBounds(100,120,100,30);
        add(label3);

        String religion[]={"Hindu","Muslim","Sikh","Christian","other"};
        comboBox=new JComboBox(religion);
        comboBox.setBackground(new Color(252,208,76));
        comboBox.setFont(new Font("Arial",Font.BOLD,14));
        comboBox.setBounds(350,120,320,30);
        add(comboBox);

        JLabel label4 = new JLabel("Category : ");
        label4.setFont(new Font("Arial",Font.BOLD,18));
        label4.setBounds(100,170,100,30);
        add(label4);

        String category[]={"General","OBC","SC","ST","other"};
        comboBox2=new JComboBox(category);
        comboBox2.setBackground(new Color(252,208,76));
        comboBox2.setFont(new Font("Arial",Font.BOLD,14));
        comboBox2.setBounds(350,170,320,30);
        add(comboBox2);

        JLabel label5 = new JLabel("Income : ");
        label5.setFont(new Font("Arial",Font.BOLD,18));
        label5.setBounds(100,220,100,30);
        add(label5);

        String Income[]={"Null","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000","Above 10,00,000"};
        comboBox3=new JComboBox(Income);
        comboBox3.setBackground(new Color(252,208,76));
        comboBox3.setFont(new Font("Arial",Font.BOLD,14));
        comboBox3.setBounds(350,220,320,30);
        add(comboBox3);

        JLabel label6 = new JLabel("Educational : ");
        label6.setFont(new Font("Arial",Font.BOLD,18));
        label6.setBounds(100,270,150,30);
        add(label6);

        String educational[]={"Non-Graduate","Graduate","Post-Graduate","Doctrate","Others"};
        comboBox4=new JComboBox(educational);
        comboBox4.setBackground(new Color(252,208,76));
        comboBox4.setFont(new Font("Arial",Font.BOLD,14));
        comboBox4.setBounds(350,270,320,30);
        add(comboBox4);

        JLabel label7 = new JLabel("Occupation : ");
        label7.setFont(new Font("Arial",Font.BOLD,18));
        label7.setBounds(100,320,150,30);
        add(label7);

        String occupation[]={"Salaried","Self-Employed","Business","Student","Retired","Other"};
        comboBox5=new JComboBox(occupation);
        comboBox5.setBackground(new Color(252,208,76));
        comboBox5.setFont(new Font("Arial",Font.BOLD,14));
        comboBox5.setBounds(350,320,320,30);
        add(comboBox5);

        JLabel label8 = new JLabel("PAN Number : ");
        label8.setFont(new Font("Arail",Font.BOLD,18));
        label8.setBounds(100,370,150,30);
        add(label8);

        textPan = new JTextField();
        textPan.setFont(new Font("Arial",Font.BOLD,14));
        textPan.setBounds(350,370,320,30);
        add(textPan);

        JLabel label9 = new JLabel("Aadhar Number : ");
        label9.setFont(new Font("Arail",Font.BOLD,18));
        label9.setBounds(100,420,180,30);
        add(label9);

        textAdhar = new JTextField();
        textAdhar.setFont(new Font("Arial",Font.BOLD,14));
        textAdhar.setBounds(350,420,320,30);
        add(textAdhar);

        JLabel label10 = new JLabel("Senior Citizen : ");
        label10.setFont(new Font("Arail",Font.BOLD,18));
        label10.setBounds(100,470,180,30);
        add(label10);

        j1 = new JRadioButton("Yes");
        j1.setFont(new Font("Arial",Font.BOLD,14));
        j1.setBounds(350,470,100,30);
        j1.setBackground(new Color(252,208,76));
        add(j1);

        j2 = new JRadioButton("No");
        j2.setFont(new Font("Arial",Font.BOLD,14));
        j2.setBounds(460,470,100,30);
        j2.setBackground(new Color(252,208,76));
        add(j2);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(j1);
        buttonGroup.add(j2);

        JLabel label11 = new JLabel("Existing Account : ");
        label11.setFont(new Font("Arail",Font.BOLD,18));
        label11.setBounds(100,520,180,30);
        add(label11);

        j3 = new JRadioButton("Yes");
        j3.setFont(new Font("Arial",Font.BOLD,14));
        j3.setBounds(350,520,100,30);
        j3.setBackground(new Color(252,208,76));
        add(j3);

        j4 = new JRadioButton("No");
        j4.setFont(new Font("Arial",Font.BOLD,14));
        j4.setBounds(460,520,100,30);
        j4.setBackground(new Color(252,208,76));
        add(j4);

        ButtonGroup buttonGroup2 = new ButtonGroup();
        buttonGroup2.add(j3);
        buttonGroup2.add(j4);

        JLabel label12 = new JLabel("Form No : ");
        label12.setFont(new Font("Arail",Font.BOLD,14));
        label12.setBounds(700,10,100,30);
        add(label12);

        JLabel label13 = new JLabel(formNo);
        label13.setFont(new Font("Arail",Font.BOLD,14));
        label13.setBounds(760,10,60,30);
        add(label13);

        next = new JButton("Next");
        next.setFont(new Font("Arial",Font.BOLD,14));
        next.setBackground(Color.white);
        next.setForeground(Color.black);
        next.setBounds(570,640,100,30);
        next.addActionListener(this);
        add(next);







        setLayout(null);
        setSize(850,750);
        setLocation(450,80);
        getContentPane().setBackground(new Color(252,208,76));

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String rel = (String) comboBox.getSelectedItem();
        String cate = (String) comboBox2.getSelectedItem();
        String inco = (String) comboBox3.getSelectedItem();
        String edu = (String) comboBox4.getSelectedItem();
        String occ = (String) comboBox5.getSelectedItem();

        String pan = textPan.getText();
        String aadhar = textAdhar.getText();

        String scitizen = " ";
        if((j1.isSelected())){
            scitizen="Yes";
        }else if((j2.isSelected())){
            scitizen="No";
        }

        String eAccount = " ";
        if((j3.isSelected())){
            scitizen="Yes";
        }else if((j4.isSelected())){
            eAccount="No";
        }

        try{
            if(textPan.getText().equals("")|| textAdhar.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Fill all the fields");
            }else{
                Conn c1 = new Conn();
                String q = "insert into signUpTwo values('"+formNo+"','"+rel+"','"+cate+"','"+inco+"','"+edu+"','"+occ+"','"+pan+"','"+aadhar+"','"+scitizen+"','"+eAccount+"')";
                c1.statement.executeUpdate(q); // value ko insert kare na hai tho apn execute update ko use kare te hai
                new SignUp3(formNo);
                setVisible(false);
            }
        }catch (Exception ex){
            ex.printStackTrace();
        }


    }

    public static void main(String []args){
        new SignUp2(""); // object signUp2
    }
}
