import java.io.*;
import java.util.*;
public class ExamManager 
{
    private List<Question> questions=new ArrayList<>();
    private List<String> userAnswers=new ArrayList<>();
    public boolean registerUser(String name,String branch,String section,String address,String mobile, String gmail,String password) 
    {
        try(BufferedReader br=new BufferedReader(new FileReader("users.txt"))) 
        {
            String line;
            while((line=br.readLine())!=null) 
            {
                String[] parts=line.split(",");
                if(parts[5].equals(gmail)) 
                return false;
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Error checking user: "+e.getMessage());
        }
        try(BufferedWriter bw=new BufferedWriter(new FileWriter("users.txt",true))) 
        {
            bw.write(name+","+branch+","+section+ ","+address+","+mobile+","+gmail+","+password);
            bw.newLine();
            return true;
        } 
        catch (IOException e) 
        {
            System.out.println("Error registering: "+e.getMessage());
            return false;
        }
    }
    public String[] loginUser(String gmail,String password) 
    {
        try (BufferedReader br=new BufferedReader(new FileReader("users.txt"))) 
        {
            String line;
            while((line = br.readLine())!=null) 
            {
                String[] parts=line.split(",");
                if(parts[5].equals(gmail)&&parts[6].equals(password)) 
                {
                    return parts;
                }
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Error logging in: "+e.getMessage());
        }
        return null;
    }
    public String[] getUserDetails(String gmail) 
    {
        try(BufferedReader br=new BufferedReader(new FileReader("users.txt"))) 
        {
            String line;
            while((line=br.readLine())!=null) 
            {
                String[] parts=line.split(",");
                if (parts[5].equals(gmail)) 
                {
                    return parts;
                }
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Error getting user details: "+e.getMessage());
        }
        return new String[0];
    }
    public String getScorecard(String gmail) 
    {
        StringBuilder sb=new StringBuilder();
        try(BufferedReader br=new BufferedReader(new FileReader("results.txt"))) 
        {
            String line;
            while((line=br.readLine())!=null) 
            {
                String[] parts=line.split(",");
                if(parts[0].equals(gmail)) 
                {
                    sb.append("Subject: ").append(parts[1]).append(", Score: ").append(parts[2]).append("\n");
                }
            }
        } 
        catch(IOException e) 
        {
            System.out.println("Error getting scorecard: "+e.getMessage());
        }
        return sb.toString();
    }
    public String getLeaderboard() 
    {
        StringBuilder sb=new StringBuilder();
        sb.append("User1: 90\nUser2: 85\nUser3: 80\n");
        return sb.toString();
    }
    public void loadQuestions(String filePath) 
    {
        questions.clear();
        userAnswers.clear();
        try(BufferedReader br=new BufferedReader(new FileReader(filePath))) 
        {
            String line;
            while((line=br.readLine())!=null) 
        {
                String text=line;
                String[] options=new String[4];
                for(int i=0;i<4;i++) 
                {
                    options[i]=br.readLine();
                }
                String correctAnswer=br.readLine();
                questions.add(new Question(text,options,correctAnswer));
                br.readLine();
            }
        } 
        catch(IOException e) 
        {
            System.out.println("Error loading questions: "+e.getMessage());
            for(int i=1;i<=20;i++) 
            {
                questions.add(new Question("Question "+i+"?",new String[]{"A", "B", "C", "D"},"A"));
            }
        }
        userAnswers=new ArrayList<>(questions.size());
        for(int i=0;i<questions.size();i++) 
        {
            userAnswers.add(null);
        }
    }
    public void submitAnswer(int index, String answer) 
    {
        userAnswers.set(index,answer);
    }
    public String getUserAnswer(int index) 
    {
        return userAnswers.get(index);
    }
    public int calculateScore() 
    {
        int score=0;
        for(int i=0;i<questions.size();i++) 
        {
            if(userAnswers.get(i)!=null&&userAnswers.get(i).equals(questions.get(i).getCorrectAnswer())) 
            {
                score++;
            }
        }
        return score;
    }
    public List<Question> getQuestions() 
    {
        return questions;
    }
    public void saveResult(String gmail,String subject,int score,int total) 
    throws IOException 
    {
        try(BufferedWriter bw=new BufferedWriter(new FileWriter("results.txt",true))) 
        {
            bw.write(gmail+","+subject+","+score+"/"+total);
            bw.newLine();
        }
    }
}