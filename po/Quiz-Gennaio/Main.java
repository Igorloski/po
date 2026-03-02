public class Main {
    public static void main(String[] args) {
        QuizGame game = new QuizGame();

        game.loadQuestions("quiz.csv");

        game.start();
    
    } 
}
