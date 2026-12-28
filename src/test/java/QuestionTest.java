import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests für die Klasse Question.
 */
class QuestionTest {

    private Question question;

    /**
     * Setup: Wird vor jedem einzelnen Test neu ausgeführt.
     * Jeder Test bekommt dadurch eine frische Frage.
     */
    @BeforeEach
    void setUp() {
        List<String> answers = new ArrayList<>();
        answers.add("git log");
        answers.add("git status");
        answers.add("git push");

        // Die zweite Antwort (Position 1) ist richtig.
        question = new Question(
                "Welcher Befehl zeigt, welche Dateien geändert wurden?",
                answers,
                1);
    }

    @Test
    void isCorrectReturnsTrueForCorrectAnswer() {
        // Exercise: die zu testende Methode aufrufen
        boolean result = question.isCorrect(1);

        // Verify: Ergebnis mit der Erwartung vergleichen
        assertTrue(result);
    }

    @Test
    void isCorrectReturnsFalseForWrongAnswer() {
        assertFalse(question.isCorrect(0));
    }

    @Test
    void getCorrectAnswerTextReturnsTextOfCorrectAnswer() {
        assertEquals("git status", question.getCorrectAnswerText());
    }
}
