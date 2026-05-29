package quiz_console_app;
import java.util.Scanner;
public class questionservice{
    question[] questions = new question[5];
    String[] selection = new String[5];
     public questionservice() {
        questions[0] = new question(1, "size of int", "2", "6", "4", "8", "4");
        questions[1] = new question(2, "size of double", "2", "6", "4", "8", "8");
        questions[2] = new question(3, "size of char", "2", "6", "4", "8", "2");
        questions[3] = new question(4, "size of long", "2", "6", "4", "8", "8");
        questions[4] = new question(5, "size of boolean", "1", "2", "4", "8", "1");
    }
    public void PlayQuiz(){
        int i=0;
        Scanner sc = new Scanner(System.in);
        for(question q: questions){
            System.out.println("Question id: " + q.getId());
            System.out.println("Question: " + q.getQuestion());
            System.out.println("Option1: " + q.getOpt1());
            System.out.println("Option2: " + q.getOpt2());
            System.out.println("Option3: " + q.getOpt3());
            System.out.println("Option4: " + q.getOpt4());
            selection[i] = sc.nextLine();
            i++;
        }
        for(String s: selection){
            System.out.println(s);
        }
    }
    public void printScore(){
        int score=0;
        for(int i=0;i<questions.length;i++){
            question que = questions[i];
            String answer= que.getAnswer();
            String useranswer = selection[i];
            if(answer.equals(useranswer)){
                score++;
            }
        }
        System.out.println("Score is: " + score);
    }
}