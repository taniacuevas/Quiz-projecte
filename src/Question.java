public class Question {
    private String text;
    private String category;
    private Answer[] answers;

    public Question(String text, String category, Answer[] answers) {
        this.text = text;
        this.category = category;
        this.answers = answers;
    }

    public String getText() {
        return text;
    }

    public String getCategory() {
        return category;
    }

    public Answer[] getAnswers() {
        return answers;
    }

    public boolean isCorrectAnswer(char selectedLabel) {
        char option = Character.toUpperCase(selectedLabel);
        for (int i = 0; i < answers.length; i++) {
            if (answers[i].getLabel() == option && answers[i].isCorrect()) {
                return true;
            }
        }
        return false;
    }

    public String getCorrectAnswerText() {
        for (int i = 0; i < answers.length; i++) {
            if (answers[i].isCorrect()) {
                return answers[i].toString();
            }
        }
        return "";
    }
}