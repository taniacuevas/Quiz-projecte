import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private String username;
    private LocalDateTime finishedAt;
    private int correctAnswers;
    private int incorrectAnswers;

    public GameRecord(String username, LocalDateTime finishedAt, int correctAnswers, int incorrectAnswers) {
        this.username = username;
        this.finishedAt = finishedAt;
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
    }

    public String getUsername() {
        return username;
    }

    public LocalDateTime getFinishedAt() {
        return finishedAt;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getIncorrectAnswers() {
        return incorrectAnswers;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "Usuari: " + username +
                " | Data: " + finishedAt.format(formatter) +
                " | Encerts: " + correctAnswers +
                " | Errors: " + incorrectAnswers;
    }
}