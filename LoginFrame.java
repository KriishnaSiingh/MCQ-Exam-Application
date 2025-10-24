import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
public class LoginFrame extends JFrame 
{
    private ExamManager examManager=new ExamManager();
    public LoginFrame() 
    {
        setTitle("Login - Online Exam System");
        setSize(500,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(230,240,255));
        JPanel panel=new JPanel(new GridBagLayout());
        panel.setBackground(new Color(230,240,255));
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(10,10,10,10);
        gbc.anchor=GridBagConstraints.WEST;
        JLabel titleLabel=new JLabel("LOGIN");
        titleLabel.setFont(new Font("Arial",Font.BOLD,28));
        titleLabel.setForeground(new Color(0,102,204));
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.gridwidth=2;
        gbc.anchor=GridBagConstraints.CENTER;
        panel.add(titleLabel,gbc);
        // Gmail ID
        JLabel gmailLabel=new JLabel("Gmail ID:");
        gmailLabel.setFont(new Font("Arial",Font.PLAIN,16));
        gbc.gridy=1;
        gbc.gridwidth=1;
        gbc.anchor=GridBagConstraints.WEST;
        panel.add(gmailLabel,gbc);
        JTextField gmailField=new JTextField(20);
        gmailField.setFont(new Font("Arial",Font.PLAIN,16));
        gbc.gridx=1;
        panel.add(gmailField,gbc);
        // Password
        JLabel passwordLabel=new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial",Font.PLAIN,16));
        gbc.gridx=0;
        gbc.gridy=2;
        panel.add(passwordLabel,gbc);
        JPasswordField passwordField=new JPasswordField(20);
        passwordField.setFont(new Font("Arial",Font.PLAIN,16));
        gbc.gridx=1;
        panel.add(passwordField,gbc);
        JButton loginButton=new JButton("Login");
        loginButton.setFont(new Font("Arial",Font.PLAIN,20));
        loginButton.setBackground(new Color(0,128,0));
        loginButton.setForeground(Color.BLACK);
        gbc.gridx=0;
        gbc.gridy=3;
        gbc.gridwidth=2;
        gbc.anchor=GridBagConstraints.CENTER;
        loginButton.addActionListener(e-> 
        {
            String gmail=gmailField.getText().trim();
            String password=new String(passwordField.getPassword()).trim();
            if (gmail.isEmpty()||password.isEmpty()) 
            {
                JOptionPane.showMessageDialog(this,"Please fill all fields!");
                return;
            }
            String[] details=examManager.loginUser(gmail,password);
            if(details!=null) 
            {
                JOptionPane.showMessageDialog(this,"Login successful!");
                dispose();
                new ProfileFrame(details,examManager);
            } 
            else 
            {
                JOptionPane.showMessageDialog(this,"Invalid credentials!");
            }
        });
        panel.add(loginButton,gbc);
        add(panel,BorderLayout.CENTER);
        setVisible(true);
    }
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(()->new LoginFrame());
    }
}