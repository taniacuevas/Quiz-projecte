public class Answer {
    private char label;
    private String text;
    private boolean isCorrect;

    public Answer(char label, String text, boolean isCorrect) {
        this.label = Character.toUpperCase(label);
        this.text = text;
        this.isCorrect = isCorrect;
    }

    public char getLabel() {
        return label;
    }

    public String getText() {
        return text;
    }

    public boolean isCorrect() {
        return isCorrect;
    }

    @Override
    public String toString() {
        return label + ") " + text;
    }
}