package quiz_console_app;
public class Main{
    public static void main(String a[]){
        questionservice qservice= new questionservice();
        qservice.PlayQuiz();
        qservice.printScore();
    }
}