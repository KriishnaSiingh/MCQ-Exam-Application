import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
public class ProfileFrame extends JFrame 
{
    private String[] userDetails;
    private ExamManager examManager;
    public ProfileFrame(String[] userDetails,ExamManager examManager) 
    {
        this.userDetails=userDetails;
        this.examManager=examManager;
        setTitle("User Profile - Online Exam System");
        setSize(700,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(230,240,255));
        JPanel panel=new JPanel(new GridBagLayout());
        panel.setBackground(new Color(230,240,255));
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(10,10,10,10);
        gbc.anchor=GridBagConstraints.WEST;
        JLabel titleLabel=new JLabel("USER PROFILE");
        titleLabel.setFont(new Font("Arial",Font.BOLD,28));
        titleLabel.setForeground(new Color(0,102,204));
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.gridwidth=2;
        gbc.anchor=GridBagConstraints.CENTER;
        panel.add(titleLabel,gbc);
        String[] labels={"Name:","Branch:","Section:","Address:","Mobile No:","Gmail ID:"};
        for(int i=0;i<labels.length;i++) 
        {
            JLabel label=new JLabel(labels[i]);
            label.setFont(new Font("Arial", Font.PLAIN, 16));
            gbc.gridy=i+1;
            gbc.gridwidth=1;
            gbc.anchor=GridBagConstraints.WEST;
            panel.add(label,gbc);
            JLabel value=new JLabel(userDetails[i]);
            value.setFont(new Font("Arial",Font.PLAIN,16));
            gbc.gridx=1;
            panel.add(value,gbc);
            gbc.gridx=0;
        }
        JLabel scorecardLabel=new JLabel("Exams Given and Scorecard:");
        scorecardLabel.setFont(new Font("Arial",Font.BOLD,18));
        gbc.gridx=0;
        gbc.gridy=7;
        gbc.gridwidth=2;
        gbc.anchor=GridBagConstraints.CENTER;
        panel.add(scorecardLabel,gbc);
        JTextArea scorecardArea=new JTextArea(examManager.getScorecard(userDetails[5]));
        scorecardArea.setEditable(false);
        scorecardArea.setFont(new Font("Arial",Font.PLAIN,16));
        scorecardArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        gbc.gridy=8;
        gbc.gridwidth=2;
        gbc.fill=GridBagConstraints.BOTH;
        gbc.weightx=1.0;
        gbc.weighty=1.0;
        panel.add(new JScrollPane(scorecardArea),gbc);
        JPanel buttonPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton chooseExamButton=new JButton("Choose Exam");
        chooseExamButton.setFont(new Font("Arial",Font.PLAIN,18));
        chooseExamButton.setBackground(new Color(0,128,0));
        chooseExamButton.setForeground(Color.BLACK);
        chooseExamButton.addActionListener(e-> 
        {
            dispose();
            new ExamSelectionFrame(userDetails,examManager);
        });
        buttonPanel.add(chooseExamButton);
        JButton logoutButton=new JButton("Logout");
        logoutButton.setFont(new Font("Arial",Font.PLAIN,18));
        logoutButton.setBackground(new Color(255, 0, 0));
        logoutButton.setForeground(Color.BLACK);
        logoutButton.addActionListener(e->
        {
            JOptionPane.showMessageDialog(this,"Logged out successfully!");
            dispose();
            new LoginFrame();
        });
        buttonPanel.add(logoutButton);
        gbc.gridy=9;
        gbc.weighty=0.0;
        gbc.fill=GridBagConstraints.NONE;
        gbc.anchor=GridBagConstraints.CENTER;
        panel.add(buttonPanel,gbc);
        add(new JScrollPane(panel),BorderLayout.CENTER);
        setVisible(true);
    }
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(()->new ProfileFrame(new String[]{"Test User", "CSE", "A", "123 St", "1234567890", "test@gmail.com", "pass"},new ExamManager()));
    }
}