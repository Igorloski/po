import java.util.List;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;

public class QuizGame {
    List<Question> questions;
    int score;

    public QuizGame() {
        this.questions = new ArrayList<>(); 
        this.score = 0;
    }

  public void loadQuestions(String filepath){
      File file = new File(filepath);

    try{
        Scanner scanner = new Scanner(file);

        if (scanner.hasNextLine()){
            scanner.nextLine();
        }
        while (scanner.hasNextLine()) {
         
            String line = scanner.nextLine();

            String[] parts= line.split(",");

            String type = parts[1].replace("\"", ""); 
             String text = parts[2].replace("\"", "");  
            String optA = parts[3].replace("\"", "");
             String optB = parts[4].replace("\"", "");
            String optC = parts[5].replace("\"", "");
             String optD = parts[6].replace("\"", "");
 
             String correctLetter = parts[7].replace("\"", "");

             int points = Integer.parseInt(parts[8].replace("\"", ""));

             if(type.equals("MC")){
               MultipleChoiceQuestion q = new MultipleChoiceQuestion(text);

                q.addDescription("a", optA);
                q.addDescription("b", optB);
                q.addDescription("c", optC);
                q.addDescription("d", optD);

             q.addAnswer(correctLetter, points);
             this.questions.add(q);      
             }
        }
        scanner.close();
        System.out.println("Ci Sono" + questions.size() + "Domande!!");
    } catch (FileNotFoundException e) {
        System.out.println("Errore" + e.getMessage());
    } catch (Exception e ) {
        System.out.println("Errore" + e.getMessage());
    }  
  } 

  public void start(){  
    Scanner scanner = new Scanner(System.in );
    System.out.println("=== BENVENUTO AL QUIZ OOP JAVA ===");
        System.out.println("Rispondi digitando la lettera (a, b, c, d) e premi Invio.");
        System.out.println("------------------------------------------------");


    for (Question q : this.questions) {

       q.displayQuestion();
       System.out.println("Inserire Risposta:");
       String input = scanner.nextLine();
       String answer = input.trim().toLowerCase();

        int points = q.evaluateAnswer(answer);

            this.score += points;

    }
   scanner.close();
   displayScore();
}


  public void displayScore(){

    System.out.println("-----------------------");
    System.out.println("---PUNTEGGIO FINALE:---");
    System.out.println("------{" + score + "}------");
    System.out.println("-----------------------");

    if (score > 18){
        System.out.println("-----SEI PASSATO!!-----");
        System.out.println("⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⢋⣥⣶⡶⣶⣩⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⢱⣿⣿⣿⣸⣿⣿⣷⣄⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣿⣿⣿⡀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢱⣿⣿⣿⣿⣿⣿⣿⣿⣿⠡⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠛⢛⣛⣛⠛⠃⢼⣿⣿⣿⣿⣿⣿⣿⣿⣵⠃⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" + //
                        "⣿⣿⣿⣿⣿⡿⢛⣁⣤⣶⣾⣿⣿⣿⣾⣿⣷⣦⣝⠻⢿⣿⣿⣿⡿⢋⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" + //
                        "⣿⣿⣿⠟⣡⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣮⣄⢙⠛⣋⣴⣿⣿⣿⣿⣿⡿⠿⠿⠿⠿⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" + //
                        "⣿⡿⢃⣾⣿⣿⣿⣿⣿⣿⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣕⠜⠿⢟⣫⣭⣶⡾⠟⠁⠈⠀⠙⣛⡿⢶⣭⣝⡻⢿⣿⣿⣿⣿⣿⣿⣿⣿\n" + //
                        "⡿⢡⣿⣿⣿⣿⣿⣿⣿⣿⠙⠛⠿⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣮⠌⢿⣫⣵⣾⣏⣤⣶⣿⣿⣿⣿⣿⣿⣶⣯⡛⠓⠉⡻⣿⣿⣿⣿⣿⣿\n" + //
                        "⣇⣾⣿⣿⣿⣿⣿⣿⡿⣫⣿⣿⣿⣷⣦⣍⠛⠿⣿⣿⣿⣿⣿⣿⡌⢸⣿⣿⣿⣿⠿⣿⡿⢿⣿⣿⣿⣿⣿⣿⣥⣤⡀⠘⣮⡻⣿⣿⣿⣿\n" + //
                        "⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣦⣌⠙⠿⣯⣻⢿⡗⢀⣿⣿⡿⡡⢊⣥⣬⣁⠹⣿⣿⣿⣿⠿⠿⢿⣿⣆⡹⣿⣜⢿⣿⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⡿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣔⢈⢿⣷⠞⣜⡿⣿⡑⣰⠿⠛⠻⢿⣧⢹⣿⡟⠕⣉⣉⣁⠪⡻⣷⡹⣿⣎⢻⣿\n" + //
                        "⡽⣿⣿⣿⣿⣿⣿⣿⢇⣛⡻⠿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⢢⢡⣾⣛⣻⠾⡇⡏⡌⠃⠘⣼⣿⠈⣿⠛⡼⠋⠛⢿⣷⣌⢿⣧⣿⣿⡎⢿\n" + //
                        "⣇⢻⣿⣿⣿⣿⣟⣟⣾⣿⣿⣧⣄⡉⡻⢿⣿⣿⣿⣿⣿⣿⡇⢸⣟⣭⣭⣛⢦⡁⡐⠐⢂⣼⡟⢠⣿⡆⠀⠋⠀⠄⢿⣿⠘⣿⣿⣿⣿⣸\n" + //
                        "⣿⣎⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣦⡀⡙⢿⣿⣿⣻⣟⠕⣼⣩⣭⣭⢙⠻⢿⠯⠘⠿⠟⢁⣾⣿⣿⣄⠐⣈⣠⣿⣿⢠⣿⣿⣿⣿⡏\n" + //
                        "⣿⣿⣦⡙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣎⠎⠿⠿⢛⣡⣾⣿⣿⣿⣿⣧⡻⣿⣿⣿⢰⣾⣿⣿⣿⣿⣿⣧⡝⢛⣁⣤⣶⣮⣿⣿⣿⡷\n" + //
                        "⣿⣿⣿⣿⣦⣝⠻⣿⣿⣿⣿⣿⣿⣿⣿⣭⣿⠄⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣇⠈⣝⠻⣿⣿⣿⣿⣿⣿⣿⣯⣶⣿⣒⠛⡳⢽⣿⣿⣿⣧\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣶⣬⣛⡛⠻⠿⠿⠟⣛⣁⠸⣿⡟⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠘⢿⣶⣬⣽⣟⣛⣛⡛⠛⢛⣫⣥⣾⣿⣿⣿⣿⣿⢹\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡆⠹⣿⣎⢿⣿⣿⣿⣿⣿⣿⣿⣇⠀⠀⠈⠛⠿⠿⠿⠟⠁⣰⣿⣿⣿⣿⣿⣿⣿⣿⢇⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡔⠽⣿⣧⡹⣿⣿⣿⣿⣿⣿⣿⣎⠷⠄⣀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⢏⣾⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣎⢘⢿⣿⣮⡻⣿⣿⣿⣿⣿⣿⣷⣅⠸⠷⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⡿⢣⣾⣿⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣄⠝⠿⣿⣾⣿⣿⣿⣿⣿⣿⣾⣭⣶⣶⣿⣿⣿⣿⣿⣿⣿⡿⢟⣴⣿⣿⣿⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣬⣈⠙⠿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⣫⣶⣿⣿⣿⣿⣿⣿\n" + //
                        "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣾⣤⣋⣽⠿⠿⠿⠿⠿⠿⣿⣛⣫⣭⣶⣿⣿⣿⣿⣿⣿⣿⣿⣿");
    } else {
    System.out.println("-----BOCCIATO!!-----");
    System.out.println("⡴⠒⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⠉⠳⡆⠀\n" + //
                "⣇⠰⠉⢙⡄⠀⠀⣴⠖⢦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣆⠁⠙⡆\n" + //
                "⠘⡇⢠⠞⠉⠙⣾⠃⢀⡼⠀⠀⠀⠀⠀⠀⠀⢀⣼⡀⠄⢷⣄⣀⠀⠀⠀⠀⠀⠀⠀⠰⠒⠲⡄⠀⣏⣆⣀⡍\n" + //
                "⠀⢠⡏⠀⡤⠒⠃⠀⡜⠀⠀⠀⠀⠀⢀⣴⠾⠛⡁⠀⠀⢀⣈⡉⠙⠳⣤⡀⠀⠀⠀⠘⣆⠀⣇⡼⢋⠀⠀⢱\n" + //
                "⠀⠘⣇⠀⠀⠀⠀⠀⡇⠀⠀⠀⠀⡴⢋⡣⠊⡩⠋⠀⠀⠀⠣⡉⠲⣄⠀⠙⢆⠀⠀⠀⣸⠀⢉⠀⢀⠿⠀⢸\n" + //
                "⠀⠀⠸⡄⠀⠈⢳⣄⡇⠀⠀⢀⡞⠀⠈⠀⢀⣴⣾⣿⣿⣿⣿⣦⡀⠀⠀⠀⠈⢧⠀⠀⢳⣰⠁⠀⠀⠀⣠⠃\n" + //
                "⠀⠀⠀⠘⢄⣀⣸⠃⠀⠀⠀⡸⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠈⣇⠀⠀⠙⢄⣀⠤⠚⠁⠀\n" + //
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄⠀⠀⠀⢹⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + //
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡀⠀⠀⢘⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + //
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀⢰⣿⣿⣿⡿⠛⠁⠀⠉⠛⢿⣿⣿⣿⣧⠀⠀⣼⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + //
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⡀⣸⣿⣿⠟⠀⠀⠀⠀⠀⠀⠀⢻⣿⣿⣿⡀⢀⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + //
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⡇⠹⠿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢿⡿⠁⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + //
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠻⣤⣞⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢢⣀⣠⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + //
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠲⢤⣀⣀⠀⢀⣀⣀⠤⠒⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
   }

  }



}
