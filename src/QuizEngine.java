import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {
    public static final int MIN_QUESTIONS = 5;
    public static final int MAX_CONSECUTIVE_ERRORS = 3;
    public static final int STREAK_FOR_BONUS = 3;
    public static final int BONUS_POINTS = 50;
    public static final int BASE_POINTS = 100;

    // Mensajes configurables según el porcentaje de aciertos
    private static final String MSG_TRAM_1 = "Ànims! Cuidar d'un animal requereix aprendre moltes coses noves. Segueix practicant!";
    private static final String MSG_TRAM_2 = "Bon començament! Ja coneixes diverses claus importants, però encara queden detalls per descobrir.";
    private static final String MSG_TRAM_3 = "Excel·lent feina! Demostres un gran coneixement sobre el benestar animal. Gairebé perfecte!";
    private static final String MSG_TRAM_4 = "Puntuació perfecta! Ets un autèntic ambaixador de la tinença responsable!";

    private QuestionBank questionBank;
    private ArrayList<GameRecord> gameHistory;

    public QuizEngine(QuestionBank questionBank) {
        this.questionBank = questionBank;
        this.gameHistory = new ArrayList<>();
    }

    public void playRound(Scanner scanner) {
        String username = askUsername(scanner);
        String category = selectCategory(scanner);

        int maxQuestions = questionBank.getQuestionsByCategory(category).length;
        int numQuestions = askQuestionCount(scanner, MIN_QUESTIONS, maxQuestions);

        Question[] questions = questionBank.getRandomQuestions(category, numQuestions);

        int correctCount = 0;
        int incorrectCount = 0;
        int consecutiveErrors = 0;
        int streak = 0;
        int score = 0;
        boolean gameOver = false;

        System.out.println("\n--- Comença el qüestionari: " + category + " ---");

        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];
            System.out.println("\nPregunta " + (i + 1) + " de " + questions.length + ":");
            System.out.println(q.getText());

            Answer[] options = q.getAnswers();
            for (int j = 0; j < options.length; j++) {
                System.out.println("  " + options[j].toString());
            }

            char userAnswer = askValidOption(scanner);

            if (q.isCorrectAnswer(userAnswer)) {
                correctCount++;
                consecutiveErrors = 0;
                streak++;
                score += BASE_POINTS;
                System.out.println("Correcte!");

                if (streak >= STREAK_FOR_BONUS) {
                    score += BONUS_POINTS;
                    System.out.println("Ratxa de " + streak + " encerts! +" + BONUS_POINTS + " punts extra!");
                }
            } else {
                incorrectCount++;
                consecutiveErrors++;
                streak = 0;
                System.out.println("Incorrecte. La resposta correcta era: " + q.getCorrectAnswerText());

                if (consecutiveErrors >= MAX_CONSECUTIVE_ERRORS) {
                    System.out.println("\nGAME OVER! Has comès 3 errors consecutius.");
                    gameOver = true;
                    break;
                }
            }
        }

        int totalAnswered = correctCount + incorrectCount;
        showFinalResult(username, correctCount, incorrectCount, totalAnswered, score, gameOver);

        GameRecord record = new GameRecord(username, LocalDateTime.now(), correctCount, incorrectCount);
        gameHistory.add(record);
    }

    private String askUsername(Scanner scanner) {
        String name = "";
        while (name.isEmpty()) {
            System.out.print("\nIntrodueix el teu nom d'usuari: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Error: El nom no pot estar buit.");
            }
        }
        return name;
    }

    private String selectCategory(Scanner scanner) {
        String[] categories = questionBank.getAvailableCategories();
        int choice = 0;

        while (choice < 1 || choice > categories.length) {
            System.out.println("\nSelecciona una categoria:");
            for (int i = 0; i < categories.length; i++) {
                System.out.println("  " + (i + 1) + ". " + categories[i]);
            }
            System.out.print("Opció: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Limpiar el salto de línea
                if (choice < 1 || choice > categories.length) {
                    System.out.println("Error: Tria un número entre 1 i " + categories.length + ".");
                }
            } else {
                System.out.println("Error: Has d'introduir un número.");
                scanner.nextLine(); // Descartar entrada incorrecta
            }
        }
        return categories[choice - 1];
    }

    private int askQuestionCount(Scanner scanner, int min, int max) {
        int count = 0;
        while (count < min || count > max) {
            System.out.print("Quantes preguntes vols respondre? (mínim " + min + ", màxim " + max + "): ");
            if (scanner.hasNextInt()) {
                count = scanner.nextInt();
                scanner.nextLine();
                if (count < min || count > max) {
                    System.out.println("Error: Ha de ser un número entre " + min + " i " + max + ".");
                }
            } else {
                System.out.println("Error: Introdueix un número vàlid.");
                scanner.nextLine();
            }
        }
        return count;
    }

    public char askValidOption(Scanner scanner) {
        while (true) {
            System.out.print("La teva resposta (A, B o C): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("A") || input.equals("B") || input.equals("C")) {
                return input.charAt(0);
            }
            System.out.println("Error: Opció no vàlida. Només s'accepta A, B o C.");
        }
    }

    public String buildFeedbackMessage(int correct, int total) {
        double percentage = 0.0;
        if (total > 0) {
            percentage = (correct * 100.0) / total;
        }

        String message;
        if (percentage <= 33.99) {
            message = MSG_TRAM_1;
        } else if (percentage <= 66.99) {
            message = MSG_TRAM_2;
        } else if (percentage < 100.0) {
            message = MSG_TRAM_3;
        } else {
            message = MSG_TRAM_4;
        }

        String formattedPercentage = String.format("%.2f", percentage);
        return "Percentatge d'encerts: " + formattedPercentage + "%. " + message;
    }

    private void showFinalResult(String username, int correct, int incorrect, int total, int score, boolean gameOver) {
        System.out.println("\n==========================================");
        System.out.println("RESULTATS DE LA PARTIDA - " + username);
        if (gameOver) {
            System.out.println("Partida finalitzada per 3 errors consecutius.");
        }
        System.out.println("Respostes correctes: " + correct);
        System.out.println("Respostes incorrectes: " + incorrect);
        System.out.println("Puntuació total: " + score + " punts");
        System.out.println(buildFeedbackMessage(correct, total));
        System.out.println("==========================================");
    }

    public ArrayList<GameRecord> getGameHistory() {
        return gameHistory;
    }

    public void printSessionStatistics() {
        System.out.println("\n=== ESTADÍSTIQUES DE LES PARTIDES JUGADES ===");
        if (gameHistory.isEmpty()) {
            System.out.println("No s'ha jugat cap partida.");
        } else {
            for (int i = 0; i < gameHistory.size(); i++) {
                System.out.println((i + 1) + ". " + gameHistory.get(i).toString());
            }
        }
    }
}