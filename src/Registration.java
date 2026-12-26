import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Registration extends JFrame implements ActionListener{
    JLabel id,name,age,gender,phone,address,grp,heading;
    JTextField id_text,name_text,age_text,phone_text,address_text;
    JRadioButton male,female;
    JButton register,reset;
    JComboBox <String> blood_grp;
    JPanel red_panel,main_panel;

    Connection con;
    Statement stmt;

    Registration()
    {
        setTitle("Donor Registration");

        main_panel= new JPanel();
        main_panel.setLayout(null);
        main_panel.setBounds(0,0,700,700);

        red_panel=new JPanel();

        red_panel.setLayout(new FlowLayout());
        red_panel.setBackground(new Color(150, 00, 00));
        red_panel.setBounds(0,0,500,50);
        red_panel.setForeground(Color.WHITE);

        heading= new JLabel("Donor Registration");
        heading.setFont(new Font("Arial",Font.BOLD,30));
        heading.setForeground(Color.WHITE);
        red_panel.add(heading);

        main_panel.add(red_panel);

        //id
        id=new JLabel("Donor ID:");
        id.setFont(new Font("Arial",Font.PLAIN,20));
        id.setBounds(50,70,350,50);

        id_text= new JTextField();
        id_text.setBounds(150,80,200,30);

        main_panel.add(id);
        main_panel.add(id_text);

        //name
        name=new JLabel("Name:");
        name.setFont(new Font("Arial",Font.PLAIN,20));
        name.setBounds(50,130,350,50);

        name_text= new JTextField();
        name_text.setBounds(150,140,200,30);

        main_panel.add(name);
        main_panel.add(name_text);

        //age
        age=new JLabel("Age:");
        age.setFont(new Font("Arial",Font.PLAIN,20));
        age.setBounds(50,190,350,50);

        age_text=new JTextField();
        age_text.setBounds(150,200,200,30);

        main_panel.add(age);
        main_panel.add(age_text);

        //gender
        gender=new JLabel("Gender:");
        gender.setFont(new Font("Arial",Font.PLAIN,20));
        gender.setBounds(50,250,350,50);

        male= new JRadioButton("Male");
        male.setBounds(150,260,80,30);
        female= new JRadioButton("Female");
        female.setBounds(250,260,80,30);

        main_panel.add(gender);
        main_panel.add(male);
        main_panel.add(female);

        //phone
        phone=new JLabel("Phone:");
        phone.setFont(new Font("Arial",Font.PLAIN,20));
        phone.setBounds(50,310,350,50);

        phone_text=new JTextField();
        phone_text.setBounds(150,320,200,30);

        main_panel.add(phone);
        main_panel.add(phone_text);

        //address
        address=new JLabel("Address:");
        address.setFont(new Font("Arial",Font.PLAIN,20));
        address.setBounds(50,370,350,50);

        address_text=new JTextField();
        address_text.setBounds(150,380,200,30);

        main_panel.add(address);
        main_panel.add(address_text);

        //blood group
        grp=new JLabel("Blood Group:");
        grp.setFont(new Font("Arial",Font.PLAIN,20));
        grp.setBounds(50,440,350,30);

        String groups[]={"A+","B+","AB+","O+", "A-","B-","AB-","O-"};
        blood_grp=new JComboBox<>(groups);
        blood_grp.setBounds(200,440,150,30);

        main_panel.add(grp);
        main_panel.add(blood_grp);

        //submit
        register = new JButton("REGISTER");
        register.setBounds(50,500,100,40);
        reset= new JButton("RESET");
        reset.setBounds(250,500,100,40);

        register.addActionListener( this);
        reset.addActionListener( this);

        main_panel.add(register);
        main_panel.add(reset);

        add(main_panel);

        setLayout(null);
        setVisible(true);
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sybsc", "root", "root");
            stmt = con.createStatement();
            System.out.println("Database created");

            String create = "create table if not exists blood_donation(id int,name varchar(50),age int,gender varchar(20),phone varchar(15),address varchar(200),blood_group varchar(10))";
            stmt.execute(create);
            System.out.println("table created");

        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if( e.getSource()==register)
        {
            String gender ="";
            if(male.isSelected())
                gender = "male";
            else if (female.isSelected())
                gender = "female";
            String insert = "insert into blood_donation values("
                    +id_text.getText()+",'"
                    +name_text.getText()+"',"
                    +age_text.getText()+",'"
                    +gender+"',"
                    +phone_text.getText()+",'"
                    +address_text.getText()+"','"
                    +blood_grp.getSelectedItem()+"')";
            try {
                stmt.executeUpdate(insert);
                System.out.println("Record inserted");
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }

        }
        if(e.getSource()==reset)
        {
            id_text.setText("");
            name_text.setText("");
            age_text.setText("");
            phone_text.setText("");
            blood_grp.setSelectedItem(false);
            address_text.setText("");
            if(male.isSelected())
                male.setSelected(false);
            else if (female.isSelected())
                female.setSelected(false);
        }
    }
}

