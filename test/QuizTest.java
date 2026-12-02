import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Proves unitàries per validar les regles de negoci, els valors límit
 * i la selecció aleatòria de preguntes.
 */
public class QuizTest {
    private QuestionBank bank;
    private QuizEngine engine;

    @BeforeEach
    void setUp() {
        bank = new QuestionBank();
        engine = new QuizEngine(bank);
    }

    @Test
    void testEachCategoryHasAtLeast20Questions() {
        for (String category : bank.getAvailableCategories()) {
            Question[] questions = bank.getQuestionsByCategory(category);
            assertTrue(questions.length >= 20,
                    "La categoria " + category + " ha de tenir almenys 20 preguntes.");
        }
    }

    @Test
    void testRandomQuestionsCountAndNoDuplicates() {
        int requested = 5;
        Question[] selected = bank.getRandomQuestions(QuestionBank.CAT_ADOPTION, requested);

        assertEquals(requested, selected.length);

        Set<String> uniqueTexts = new HashSet<>();
        for (Question q : selected) {
            assertTrue(uniqueTexts.add(q.getText()), "No hi pot haver preguntes repetides a la mateixa partida.");
        }
    }

    @Test
    void testQuestionValidationCaseInsensitive() {
        Answer[] answers = {
                new Answer('A', "Incorrecta", false),
                new Answer('B', "Correcta", true),
                new Answer('C', "Incorrecta", false)
        };
        Question q = new Question("Pregunta de prova", "Categoria", answers);

        assertTrue(q.isCorrectAnswer('B'));
        assertTrue(q.isCorrectAnswer('b'));
        assertFalse(q.isCorrectAnswer('A'));
        assertFalse(q.isCorrectAnswer('x'));
    }

    @Test
    void testFeedbackMessageBoundaryValues() {
        // 0% -> Tram 1 (0% - 33%)
        String msg0 = engine.buildFeedbackMessage(0, 5);
        assertTrue(msg0.contains("0,00%") || msg0.contains("0.00%"));
        assertTrue(msg0.contains("Ànims!"));

        // 33.33% (1 de 3) -> Tram 1 (< 34%)
        String msg33 = engine.buildFeedbackMessage(1, 3);
        assertTrue(msg33.contains("Ànims!"));

        // 34% - 66% (3 de 5 = 60%) -> Tram 2
        String msg60 = engine.buildFeedbackMessage(3, 5);
        assertTrue(msg60.contains("Bon començament!"));

        // 67% - 99% (4 de 5 = 80%) -> Tram 3
        String msg80 = engine.buildFeedbackMessage(4, 5);
        assertTrue(msg80.contains("Excel·lent feina!"));

        // 100% (5 de 5) -> Tram 4
        String msg100 = engine.buildFeedbackMessage(5, 5);
        assertTrue(msg100.contains("Puntuació perfecta!"));
    }
}