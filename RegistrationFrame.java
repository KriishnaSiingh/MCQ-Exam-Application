import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
public class RegistrationFrame extends JFrame 
{
    private ExamManager examManager=new ExamManager();
    public RegistrationFrame() 
    {
        setTitle("Registration - Online Exam System");
        setSize(600,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(230,240,255));
        JPanel panel=new JPanel(new GridBagLayout());
        panel.setBackground(new Color(230,240,255));
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(10,10,10,10);
        gbc.anchor=GridBagConstraints.WEST;
        JLabel titleLabel=new JLabel("REGESTRATION");
        titleLabel.setFont(new Font("Roboto",Font.BOLD,32));
        titleLabel.setForeground(new Color(0,102,204));
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.gridwidth=2;
        gbc.anchor=GridBagConstraints.CENTER;
        panel.add(titleLabel,gbc);
        JLabel nameLabel=new JLabel("Name:");
        nameLabel.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridy=1;
        gbc.gridwidth=1;
        gbc.anchor=GridBagConstraints.WEST;
        panel.add(nameLabel,gbc);
        JTextField nameField=new JTextField(20);
        nameField.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=1;
        panel.add(nameField,gbc);
        JLabel branchLabel=new JLabel("Branch:");
        branchLabel.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=0;
        gbc.gridy=2;
        panel.add(branchLabel,gbc);
        JTextField branchField=new JTextField(20);
        branchField.setFont(new Font("Arial",Font.PLAIN,16));
        gbc.gridx=1;
        panel.add(branchField,gbc);
        JLabel sectionLabel=new JLabel("Section:");
        sectionLabel.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=0;
        gbc.gridy=3;
        panel.add(sectionLabel,gbc);
        JTextField sectionField=new JTextField(20);
        sectionField.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=1;
        panel.add(sectionField,gbc);
        JLabel addressLabel=new JLabel("Address:");
        addressLabel.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=0;
        gbc.gridy=4;
        panel.add(addressLabel,gbc);
        JTextField addressField=new JTextField(20);
        addressField.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=1;
        panel.add(addressField,gbc);
        JLabel mobileLabel=new JLabel("Mobile No:");
        mobileLabel.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=0;
        gbc.gridy=5;
        panel.add(mobileLabel,gbc);
        JTextField mobileField=new JTextField(20);
        mobileField.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=1;
        panel.add(mobileField,gbc);
        JLabel gmailLabel=new JLabel("Gmail ID:");
        gmailLabel.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=0;
        gbc.gridy=6;
        panel.add(gmailLabel,gbc);
        JTextField gmailField=new JTextField(20);
        gmailField.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=1;
        panel.add(gmailField,gbc);
        JLabel passwordLabel=new JLabel("Password:");
        passwordLabel.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=0;
        gbc.gridy=7;
        panel.add(passwordLabel,gbc);
        JPasswordField passwordField=new JPasswordField(20);
        passwordField.setFont(new Font("Roboto",Font.PLAIN,16));
        gbc.gridx=1;
        panel.add(passwordField,gbc);
        JButton registerButton=new JButton("Register");
        registerButton.setFont(new Font("Roboto",Font.PLAIN,20));
        registerButton.setBackground(new Color(0,128,0));
        registerButton.setForeground(Color.BLACK);
        gbc.gridx=0;
        gbc.gridy=8;
        gbc.gridwidth=2;
        gbc.anchor=GridBagConstraints.CENTER;
        registerButton.addActionListener(e-> 
        {
            String name=nameField.getText().trim();
            String branch=branchField.getText().trim();
            String section=sectionField.getText().trim();
            String address=addressField.getText().trim();
            String mobile=mobileField.getText().trim();
            String gmail=gmailField.getText().trim();
            String password=new String(passwordField.getPassword()).trim();
            if(name.isEmpty()||branch.isEmpty()||section.isEmpty()||address.isEmpty()||mobile.isEmpty()||gmail.isEmpty()||password.isEmpty()) 
            {
                JOptionPane.showMessageDialog(this,"Please fill all fields!");
                return;
            }
            if(examManager.registerUser(name,branch,section,address,mobile,gmail,password)) 
            {
                JOptionPane.showMessageDialog(this,"Registration successful! Please login.");
                dispose();
                new LoginFrame();
            } 
            else 
            {
                JOptionPane.showMessageDialog(this,"User already exists!");
            }
        });
        panel.add(registerButton,gbc);
        add(new JScrollPane(panel),BorderLayout.CENTER);
        setVisible(true);
    }
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(()->new RegistrationFrame());
    }
}