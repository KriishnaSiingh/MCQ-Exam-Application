import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Collections;
import java.io.IOException;
public class ExamFrame extends JFrame 
{
    private String gmail;
    private String subject;
    private ExamManager examManager;
    private JLabel questionLabel;
    private JRadioButton[] options;
    private ButtonGroup buttonGroup;
    private JButton prevButton,submitButton,nextButton,finishButton,logoutButton;
    private int currentQuestionIndex;
    private JLabel timerLabel;
    private JProgressBar progressBar;
    private Timer timer;
    private int remainingTime=1200;
    public ExamFrame(String gmail,String subject,ExamManager examManager) 
    {
        this.gmail=gmail;
        this.subject=subject;
        this.examManager=examManager;
        setTitle("Exam - "+subject);
        setSize(600,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245,245,245));
        examManager.loadQuestions(subject.toLowerCase().replaceAll("\\s+","")+".txt");
        Collections.shuffle(examManager.getQuestions());
        JPanel questionPanel=new JPanel(new GridBagLayout());
        questionPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(10,10,10,10);
        gbc.anchor=GridBagConstraints.WEST;
        questionLabel=new JLabel("",SwingConstants.LEFT);
        questionLabel.setFont(new Font("Arial",Font.BOLD,18));
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.gridwidth=1;
        questionPanel.add(questionLabel,gbc);
        options=new JRadioButton[4];
        buttonGroup=new ButtonGroup();
        for(int i=0;i<4;i++) 
        {
            options[i]=new JRadioButton();
            options[i].setFont(new Font("Arial",Font.PLAIN,16));
            options[i].setFocusPainted(false);
            options[i].setBackground(Color.WHITE);
            options[i].setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200,200,200),1),
                BorderFactory.createEmptyBorder(5,10,5,10)));
            buttonGroup.add(options[i]);
            gbc.gridy=i+1;
            questionPanel.add(options[i],gbc);
        }
        prevButton=new JButton("Previous");
        prevButton.setFont(new Font("Arial",Font.PLAIN,16));
        prevButton.setBackground(new Color(0,0,128));
        prevButton.setForeground(Color.BLACK);
        prevButton.setFocusPainted(false);
        prevButton.setBorder(BorderFactory.createRaisedBevelBorder());
        submitButton=new JButton("Submit");
        submitButton.setFont(new Font("Arial",Font.PLAIN,16));
        submitButton.setBackground(new Color(255,165,0));
        submitButton.setForeground(Color.BLACK);
        submitButton.setFocusPainted(false);
        submitButton.setBorder(BorderFactory.createRaisedBevelBorder());
        nextButton=new JButton("Next");
        nextButton.setFont(new Font("Arial",Font.PLAIN,16));
        nextButton.setBackground(new Color(0,128,0));
        nextButton.setForeground(Color.BLACK);
        nextButton.setFocusPainted(false);
        nextButton.setBorder(BorderFactory.createRaisedBevelBorder());
        finishButton=new JButton("Finish");
        finishButton.setFont(new Font("Arial",Font.PLAIN,16));
        finishButton.setBackground(new Color(128,0,0));
        finishButton.setForeground(Color.BLACK);
        finishButton.setFocusPainted(false);
        finishButton.setBorder(BorderFactory.createRaisedBevelBorder());
        logoutButton=new JButton("Logout");
        logoutButton.setFont(new Font("Arial",Font.PLAIN,16));
        logoutButton.setBackground(new Color(255,0,0));
        logoutButton.setForeground(Color.BLACK);
        logoutButton.setFocusPainted(false);
        logoutButton.setBorder(BorderFactory.createRaisedBevelBorder());
        JPanel buttonPanel=new JPanel(new FlowLayout(FlowLayout.CENTER,20,5));
        buttonPanel.add(prevButton);
        buttonPanel.add(submitButton);
        buttonPanel.add(nextButton);
        buttonPanel.add(finishButton);
        buttonPanel.add(logoutButton);
        timerLabel=new JLabel("Time left: 20:00",SwingConstants.CENTER);
        timerLabel.setFont(new Font("Arial",Font.BOLD,16));
        timerLabel.setForeground(Color.RED);
        progressBar=new JProgressBar(0,examManager.getQuestions().size());
        progressBar.setStringPainted(true);
        JPanel southPanel=new JPanel(new BorderLayout());
        southPanel.add(progressBar,BorderLayout.NORTH);
        southPanel.add(buttonPanel,BorderLayout.CENTER);
        add(timerLabel,BorderLayout.NORTH);
        add(questionPanel,BorderLayout.CENTER);
        add(southPanel,BorderLayout.SOUTH);
        prevButton.addActionListener(e-> 
        {
            saveCurrentAnswer();
            currentQuestionIndex--;
            loadQuestion();
        });
        submitButton.addActionListener(e->saveCurrentAnswer());
        nextButton.addActionListener(e-> 
        {
            saveCurrentAnswer();
            currentQuestionIndex++;
            loadQuestion();
        });
        finishButton.addActionListener(e->endExam());
        logoutButton.addActionListener(e-> 
        {
            if(timer!=null) 
            timer.cancel();
            JOptionPane.showMessageDialog(this,"Logged out successfully!");
            dispose();
            new LoginFrame();
        });
        loadQuestion();
        startCountdownTimer();
        setVisible(true);
    }
    private void loadQuestion() 
    {
        if(currentQuestionIndex<examManager.getQuestions().size()) 
        {
            Question q=examManager.getQuestions().get(currentQuestionIndex);
            questionLabel.setText("Q"+(currentQuestionIndex+1)+": "+q.getText());
            for(int i=0;i<4;i++) 
            {
                options[i].setText(q.getOptions()[i]);
                options[i].setActionCommand(q.getOptions()[i]);
            }
            String savedAnswer=examManager.getUserAnswer(currentQuestionIndex);
            buttonGroup.clearSelection();
            if (savedAnswer!=null) 
            {
                for(JRadioButton opt:options) 
                {
                    if(opt.getActionCommand().equals(savedAnswer)) 
                    {
                        opt.setSelected(true);
                        break;
                    }
                }
            }
            prevButton.setEnabled(currentQuestionIndex>0);
            nextButton.setEnabled(currentQuestionIndex<examManager.getQuestions().size()-1);
            finishButton.setEnabled(true);
            progressBar.setValue(currentQuestionIndex+1);
            progressBar.setString("Progress: "+(currentQuestionIndex+1)+"/"+examManager.getQuestions().size());
        }
    }
    private void saveCurrentAnswer() 
    {
        if (buttonGroup.getSelection()!=null) 
        {
            String selected=buttonGroup.getSelection().getActionCommand();
            examManager.submitAnswer(currentQuestionIndex,selected);
            buttonGroup.clearSelection();
        }
    }
    private void startCountdownTimer() 
    {
        timer=new Timer();
        timer.scheduleAtFixedRate(new TimerTask() 
        {
            @Override
            public void run() 
            {
                if(remainingTime>0) 
                {
                    remainingTime--;
                    int minutes=remainingTime/60;
                    int seconds=remainingTime%60;
                    SwingUtilities.invokeLater(()->timerLabel.setText(String.format("Time left: %02d:%02d",minutes,seconds)));
                } 
                else 
                {
                    timer.cancel();
                    endExam();
                }
            }
        },1000,1000);
    }
    private void endExam() 
    {
        if(timer!=null) 
        timer.cancel();
        int score=examManager.calculateScore();
        try 
        {
            examManager.saveResult(gmail,subject,score,examManager.getQuestions().size());
            JOptionPane.showMessageDialog(this,"Exam Finished! Score: "+score+"/"+examManager.getQuestions().size());
        } 
        catch (IOException e) 
        {
            System.out.println("Error saving result: "+e.getMessage());
        }
        dispose();
        new ProfileFrame(examManager.getUserDetails(gmail),examManager);
    }
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(()->new ExamFrame("test@gmail.com","Operating System",new ExamManager()));
    }
}