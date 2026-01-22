package org.douglas.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para a classe Question
 * Foca no sistema de progressão de dificuldade
 */
public class QuestionTest {

    private Question question;

    @BeforeEach
    public void setup() {
        question = new Question(
            1L,
            "Qual é a resposta?",
            List.of("A", "B", "C", "D"),
            1,
            "Java",
            DifficultyLevel.NIVEL_3 // Dificuldade base: Médio
        );
    }

    @Test
    public void testQuestionStartsAtLevel5() {
        // REGRA: Todas as questões começam no Nível 5, independente da dificuldade base
        assertEquals(DifficultyLevel.NIVEL_5, question.getCurrentDifficulty());
        assertEquals(5, question.getCurrentDifficulty().getLevel());
        assertEquals(DifficultyLevel.NIVEL_3, question.getBaseDifficulty());
    }

    @Test
    public void testQuestionDefaultConstructor() {
        Question q = new Question();
        assertEquals(DifficultyLevel.NIVEL_5, q.getCurrentDifficulty());
    }

    @Test
    public void testDecreaseDifficulty() {
        // Simular acerto: 5 -> 4
        question.decreaseDifficulty();
        assertEquals(DifficultyLevel.NIVEL_4, question.getCurrentDifficulty());
        assertEquals(4, question.getCurrentDifficulty().getLevel());
    }

    @Test
    public void testIncreaseDifficulty() {
        // Simular erro: 5 -> 5 (já está no máximo)
        question.increaseDifficulty();
        assertEquals(DifficultyLevel.NIVEL_5, question.getCurrentDifficulty());

        // Abaixar para 3 e então aumentar
        question.setCurrentDifficulty(DifficultyLevel.NIVEL_3);
        question.increaseDifficulty();
        assertEquals(DifficultyLevel.NIVEL_4, question.getCurrentDifficulty());
    }

    @Test
    public void testResetDifficulty() {
        // Mudar para nível 1
        question.setCurrentDifficulty(DifficultyLevel.NIVEL_1);
        assertEquals(1, question.getCurrentDifficulty().getLevel());

        // Reset deve voltar para nível 5
        question.resetDifficulty();
        assertEquals(DifficultyLevel.NIVEL_5, question.getCurrentDifficulty());
        assertEquals(5, question.getCurrentDifficulty().getLevel());
    }

    @Test
    public void testMultipleCorrectAnswers() {
        // Simular 4 acertos consecutivos: 5 -> 4 -> 3 -> 2 -> 1
        assertEquals(5, question.getCurrentDifficulty().getLevel());

        question.decreaseDifficulty();
        assertEquals(4, question.getCurrentDifficulty().getLevel());

        question.decreaseDifficulty();
        assertEquals(3, question.getCurrentDifficulty().getLevel());

        question.decreaseDifficulty();
        assertEquals(2, question.getCurrentDifficulty().getLevel());

        question.decreaseDifficulty();
        assertEquals(1, question.getCurrentDifficulty().getLevel());

        // Mais um acerto não deve mudar (já está no mínimo)
        question.decreaseDifficulty();
        assertEquals(1, question.getCurrentDifficulty().getLevel());
    }

    @Test
    public void testMultipleWrongAnswers() {
        // Começar no nível 1
        question.setCurrentDifficulty(DifficultyLevel.NIVEL_1);

        // Simular 4 erros consecutivos: 1 -> 2 -> 3 -> 4 -> 5
        question.increaseDifficulty();
        assertEquals(2, question.getCurrentDifficulty().getLevel());

        question.increaseDifficulty();
        assertEquals(3, question.getCurrentDifficulty().getLevel());

        question.increaseDifficulty();
        assertEquals(4, question.getCurrentDifficulty().getLevel());

        question.increaseDifficulty();
        assertEquals(5, question.getCurrentDifficulty().getLevel());

        // Mais um erro não deve mudar (já está no máximo)
        question.increaseDifficulty();
        assertEquals(5, question.getCurrentDifficulty().getLevel());
    }

    @Test
    public void testAlternatingAnswers() {
        // Simular acertos e erros alternados
        assertEquals(5, question.getCurrentDifficulty().getLevel());

        // Acerto: 5 -> 4
        question.decreaseDifficulty();
        assertEquals(4, question.getCurrentDifficulty().getLevel());

        // Erro: 4 -> 5
        question.increaseDifficulty();
        assertEquals(5, question.getCurrentDifficulty().getLevel());

        // 2 Acertos: 5 -> 4 -> 3
        question.decreaseDifficulty();
        question.decreaseDifficulty();
        assertEquals(3, question.getCurrentDifficulty().getLevel());

        // Erro: 3 -> 4
        question.increaseDifficulty();
        assertEquals(4, question.getCurrentDifficulty().getLevel());
    }

    @Test
    public void testGetDifficultyString() {
        // Testar o método de compatibilidade getDifficulty()
        assertEquals("Nível 5 - Muito Difícil", question.getDifficulty());

        question.setCurrentDifficulty(DifficultyLevel.NIVEL_1);
        assertEquals("Nível 1 - Muito Fácil", question.getDifficulty());
    }

    @Test
    public void testGetDifficultyWithNullCurrent() {
        question.setCurrentDifficulty(null);
        // Deve retornar o padrão (Nível 5)
        assertEquals("Nível 5 - Muito Difícil", question.getDifficulty());
    }

    @Test
    public void testBaseDifficultyDoesNotChange() {
        // A dificuldade base nunca deve mudar
        DifficultyLevel originalBase = question.getBaseDifficulty();

        question.decreaseDifficulty();
        question.decreaseDifficulty();
        question.increaseDifficulty();

        assertEquals(originalBase, question.getBaseDifficulty());
        assertEquals(DifficultyLevel.NIVEL_3, question.getBaseDifficulty());
    }

    @Test
    public void testQuestionWithDifferentBaseLevels() {
        // Todas devem começar no Nível 5, independente da base
        Question q1 = new Question(1L, "Q1", List.of("A", "B"), 0, "Java", DifficultyLevel.NIVEL_1);
        Question q2 = new Question(2L, "Q2", List.of("A", "B"), 0, "Java", DifficultyLevel.NIVEL_3);
        Question q3 = new Question(3L, "Q3", List.of("A", "B"), 0, "Java", DifficultyLevel.NIVEL_5);

        assertEquals(5, q1.getCurrentDifficulty().getLevel());
        assertEquals(5, q2.getCurrentDifficulty().getLevel());
        assertEquals(5, q3.getCurrentDifficulty().getLevel());

        assertEquals(1, q1.getBaseDifficulty().getLevel());
        assertEquals(3, q2.getBaseDifficulty().getLevel());
        assertEquals(5, q3.getBaseDifficulty().getLevel());
    }

    @Test
    public void testProgressionScenario() {
        // Cenário real: usuário respondendo um simulado

        // Questão 1: Acerto (5 -> 4)
        question.decreaseDifficulty();
        assertEquals(4, question.getCurrentDifficulty().getLevel());

        // Questão 2: Acerto (4 -> 3)
        question.decreaseDifficulty();
        assertEquals(3, question.getCurrentDifficulty().getLevel());

        // Questão 3: Erro (3 -> 4)
        question.increaseDifficulty();
        assertEquals(4, question.getCurrentDifficulty().getLevel());

        // Questão 4: Acerto (4 -> 3)
        question.decreaseDifficulty();
        assertEquals(3, question.getCurrentDifficulty().getLevel());

        // Questão 5: Acerto (3 -> 2)
        question.decreaseDifficulty();
        assertEquals(2, question.getCurrentDifficulty().getLevel());
    }

    @Test
    public void testAllGettersAndSetters() {
        question.setId(999L);
        assertEquals(999L, question.getId());

        question.setText("Nova pergunta?");
        assertEquals("Nova pergunta?", question.getText());

        List<String> newOptions = List.of("X", "Y", "Z");
        question.setOptions(newOptions);
        assertEquals(newOptions, question.getOptions());

        question.setCorrectAnswerIndex(2);
        assertEquals(2, question.getCorrectAnswerIndex());

        question.setCategory("Algoritmos");
        assertEquals("Algoritmos", question.getCategory());

        question.setBaseDifficulty(DifficultyLevel.NIVEL_1);
        assertEquals(DifficultyLevel.NIVEL_1, question.getBaseDifficulty());

        question.setCurrentDifficulty(DifficultyLevel.NIVEL_2);
        assertEquals(DifficultyLevel.NIVEL_2, question.getCurrentDifficulty());
    }
}
