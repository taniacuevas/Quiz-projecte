import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QuestionBank bank = new QuestionBank();
        QuizEngine engine = new QuizEngine(bank);

        System.out.println("==================================================");
        System.out.println("  QUIZ: RESPONSABILITAT DAVANT DE LES MASCOTES");
        System.out.println("==================================================");

        boolean keepPlaying = true;
        while (keepPlaying) {
            engine.playRound(scanner);
            keepPlaying = askPlayAgain(scanner);
        }

        engine.printSessionStatistics();
        System.out.println("\nGràcies per jugar i cuidar dels animals! Fins aviat!");
        scanner.close();
    }

    private static boolean askPlayAgain(Scanner scanner) {
        while (true) {
            System.out.print("\nVols tornar a jugar? (S/N): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("S") || input.equals("SI") || input.equals("SÍ")) {
                return true;
            }
            if (input.equals("N") || input.equals("NO")) {
                return false;
            }
            System.out.println("Error: Respon 'S' per tornar a jugar o 'N' per sortir.");
        }
    }
}