import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
public class ExamSelectionFrame extends JFrame 
{
    private String[] userDetails;
    private ExamManager examManager;
    public ExamSelectionFrame(String[] userDetails, ExamManager examManager) 
    {
        this.userDetails=userDetails;
        this.examManager=examManager;
        setTitle("Choose Exam - Online Exam System");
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
        JLabel titleLabel=new JLabel("Choose Exam Subject");
        titleLabel.setFont(new Font("Arial",Font.BOLD, 36));
        titleLabel.setForeground(new Color(0,102,204));
        gbc.gridx=0;
        gbc.gridy=0;
        panel.add(titleLabel,gbc);
        String[] subjects={"Operating System", "Computer Architecture and Parallel Processing", "Data Structures and Algorithms", "Artificial Intelligence"};
        for (int i=0;i<subjects.length;i++) 
        {
            JButton subjectButton=new JButton(subjects[i]);
            subjectButton.setFont(new Font("Arial",Font.PLAIN,18));
            subjectButton.setBackground(new Color(0,128,0));
            subjectButton.setForeground(Color.BLACK);
            gbc.gridy=i+1;
            final int index=i;
            subjectButton.addActionListener(e-> 
            {
                new ExamFrame(userDetails[5],subjects[index],examManager);
                dispose();
            });
            panel.add(subjectButton,gbc);
        }
        add(panel,BorderLayout.CENTER);
        setVisible(true);
    }
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(()->new ExamSelectionFrame(new String[]{"Test User", "CSE", "A", "123 St", "1234567890", "test@gmail.com", "pass"},new ExamManager()));
    }
}