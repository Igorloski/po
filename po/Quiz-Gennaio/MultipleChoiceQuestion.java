import java.util.HashMap;
import java.util.Map;

public class MultipleChoiceQuestion extends Question {
 
    private Map<String, String> description;

   public MultipleChoiceQuestion(String questionText){

    super(questionText);
    this.description = new HashMap<>();
   }

   public void addDescription(String key, String text){
    this.description.put(key, text);
   }
    
    @Override
    public void displayQuestion() {
        System.out.println("------------------------------------------------");

        System.out.println(super.questionText);
        
        for ( String key : this.description.keySet()){
              String text = this.description.get(key);
              System.out.println(key + ")" + text);

        System.out.println("------------------------------------------------");
        }

    }
    @Override
    public int getScore() {
        return 0; 
    }
          
}

  

