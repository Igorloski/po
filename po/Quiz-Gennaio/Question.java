import java.util.Map;
import java.util.HashMap;

public abstract class Question implements Scorable {
    

    protected String questionText;
    protected Map<String, Integer> answers;

    public Question(String questionText){
        this.questionText = questionText;
        this.answers = new HashMap<>();
    }
   public void addAnswer(String option, int score){
      answers.put(option ,score);
   }
   public void displayQuestion() {
     System.out.println(this.questionText);
    System.out.println("Opzioni disponibili: " + this.answers.keySet());
   }
   public int evaluateAnswer(String givenAnswer){
    return this.answers.getOrDefault(givenAnswer, 0);
   }
}
