package org.douglas.service;

import org.douglas.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para o SimulatorService
 * Foca no sistema de progressão de dificuldade durante o simulado
 */
public class SimulatorServiceProgressionTest {

    private SimulatorService simulatorService;
    private QuestionService questionService;

    @BeforeEach
    public void setup() {
        questionService = new QuestionService();
        simulatorService = new SimulatorService();

        // Injetar manualmente o questionService
        try {
            var field = SimulatorService.class.getDeclaredField("questionService");
            field.setAccessible(true);
            field.set(simulatorService, questionService);
        } catch (Exception e) {
            fail("Erro ao configurar teste: " + e.getMessage());
        }
    }

    @Test
    public void testAllQuestionsStartAtLevel5() {
        // Criar simulado e verificar que todas começam no nível 5
        SimulatorRequest request = new SimulatorRequest(5, null, null);
        SimulatorResponse response = simulatorService.createSimulator(request);

        for (QuestionResponse q : response.getQuestions()) {
            assertEquals(5, q.getDifficultyLevel());
            assertTrue(q.getDifficulty().contains("Nível 5"));
        }
    }

    @Test
    public void testProgressionAfterCorrectAnswer() {
        // Criar simulado
        SimulatorRequest request = new SimulatorRequest(1, null, null);
        SimulatorResponse response = simulatorService.createSimulator(request);

        QuestionResponse question = response.getQuestions().get(0);

        // Verificar nível inicial
        assertEquals(5, question.getDifficultyLevel());

        // Simular resposta correta
        Map<Long, Integer> answers = new HashMap<>();

        // Obter o índice correto da questão original
        Question originalQuestion = questionService.getQuestionById(question.getId());
        answers.put(question.getId(), originalQuestion.getCorrectAnswerIndex());

        AnswerRequest answerRequest = new AnswerRequest(response.getSimulatorId(), answers);
        ResultResponse result = simulatorService.submitAnswers(answerRequest);

        // Verificar resultado
        assertEquals(1, result.getCorrectAnswers());
        assertEquals(0, result.getWrongAnswers());
        assertTrue(result.getQuestionResults().get(question.getId()));

        // Verificar que a dificuldade diminuiu (5 -> 4)
        List<Question> simulatorQuestions = simulatorService.getSimulatorQuestions(response.getSimulatorId());
        assertEquals(4, simulatorQuestions.get(0).getCurrentDifficulty().getLevel());
    }

    @Test
    public void testProgressionAfterWrongAnswer() {
        // Criar simulado
        SimulatorRequest request = new SimulatorRequest(1, null, null);
        SimulatorResponse response = simulatorService.createSimulator(request);

        QuestionResponse question = response.getQuestions().get(0);

        // Simular resposta errada (índice diferente do correto)
        Map<Long, Integer> answers = new HashMap<>();
        Question originalQuestion = questionService.getQuestionById(question.getId());
        int wrongAnswer = (originalQuestion.getCorrectAnswerIndex() + 1) % originalQuestion.getOptions().size();
        answers.put(question.getId(), wrongAnswer);

        AnswerRequest answerRequest = new AnswerRequest(response.getSimulatorId(), answers);
        ResultResponse result = simulatorService.submitAnswers(answerRequest);

        // Verificar resultado
        assertEquals(0, result.getCorrectAnswers());
        assertEquals(1, result.getWrongAnswers());
        assertFalse(result.getQuestionResults().get(question.getId()));

        // Verificar que a dificuldade permanece no máximo (5 -> 5)
        List<Question> simulatorQuestions = simulatorService.getSimulatorQuestions(response.getSimulatorId());
        assertEquals(5, simulatorQuestions.get(0).getCurrentDifficulty().getLevel());
    }

    @Test
    public void testMultipleCorrectAnswersProgression() {
        // Criar simulado com 5 questões
        SimulatorRequest request = new SimulatorRequest(5, null, null);
        SimulatorResponse response = simulatorService.createSimulator(request);

        // Responder todas corretamente
        Map<Long, Integer> answers = new HashMap<>();
        for (QuestionResponse qr : response.getQuestions()) {
            Question q = questionService.getQuestionById(qr.getId());
            answers.put(qr.getId(), q.getCorrectAnswerIndex());
        }

        AnswerRequest answerRequest = new AnswerRequest(response.getSimulatorId(), answers);
        ResultResponse result = simulatorService.submitAnswers(answerRequest);

        // Verificar que acertou todas
        assertEquals(5, result.getCorrectAnswers());
        assertEquals(0, result.getWrongAnswers());
        assertEquals(100.0, result.getScorePercentage());

        // Verificar que todas as questões diminuíram de nível (5 -> 4)
        List<Question> simulatorQuestions = simulatorService.getSimulatorQuestions(response.getSimulatorId());
        for (Question q : simulatorQuestions) {
            assertEquals(4, q.getCurrentDifficulty().getLevel());
        }
    }

    @Test
    public void testMultipleWrongAnswersRegression() {
        // Criar simulado
        SimulatorRequest request = new SimulatorRequest(3, null, null);
        SimulatorResponse response = simulatorService.createSimulator(request);

        // Responder todas erradas
        Map<Long, Integer> answers = new HashMap<>();
        for (QuestionResponse qr : response.getQuestions()) {
            Question q = questionService.getQuestionById(qr.getId());
            int wrongAnswer = (q.getCorrectAnswerIndex() + 1) % q.getOptions().size();
            answers.put(qr.getId(), wrongAnswer);
        }

        AnswerRequest answerRequest = new AnswerRequest(response.getSimulatorId(), answers);
        ResultResponse result = simulatorService.submitAnswers(answerRequest);

        // Verificar que errou todas
        assertEquals(0, result.getCorrectAnswers());
        assertEquals(3, result.getWrongAnswers());
        assertEquals(0.0, result.getScorePercentage());

        // Verificar que todas permanecem no nível 5 (já estavam no máximo)
        List<Question> simulatorQuestions = simulatorService.getSimulatorQuestions(response.getSimulatorId());
        for (Question q : simulatorQuestions) {
            assertEquals(5, q.getCurrentDifficulty().getLevel());
        }
    }

    @Test
    public void testMixedAnswersProgression() {
        // Criar simulado com 4 questões
        SimulatorRequest request = new SimulatorRequest(4, null, null);
        SimulatorResponse response = simulatorService.createSimulator(request);

        Map<Long, Integer> answers = new HashMap<>();
        List<QuestionResponse> questions = response.getQuestions();

        // Q1: Correta
        Question q1 = questionService.getQuestionById(questions.get(0).getId());
        answers.put(q1.getId(), q1.getCorrectAnswerIndex());

        // Q2: Errada
        Question q2 = questionService.getQuestionById(questions.get(1).getId());
        answers.put(q2.getId(), (q2.getCorrectAnswerIndex() + 1) % q2.getOptions().size());

        // Q3: Correta
        Question q3 = questionService.getQuestionById(questions.get(2).getId());
        answers.put(q3.getId(), q3.getCorrectAnswerIndex());

        // Q4: Correta
        Question q4 = questionService.getQuestionById(questions.get(3).getId());
        answers.put(q4.getId(), q4.getCorrectAnswerIndex());

        AnswerRequest answerRequest = new AnswerRequest(response.getSimulatorId(), answers);
        ResultResponse result = simulatorService.submitAnswers(answerRequest);

        // Verificar resultado: 3 certas, 1 errada = 75%
        assertEquals(3, result.getCorrectAnswers());
        assertEquals(1, result.getWrongAnswers());
        assertEquals(75.0, result.getScorePercentage());

        // Verificar progressão individual
        List<Question> simulatorQuestions = simulatorService.getSimulatorQuestions(response.getSimulatorId());
        assertEquals(4, simulatorQuestions.get(0).getCurrentDifficulty().getLevel()); // Correta: 5->4
        assertEquals(5, simulatorQuestions.get(1).getCurrentDifficulty().getLevel()); // Errada: 5->5
        assertEquals(4, simulatorQuestions.get(2).getCurrentDifficulty().getLevel()); // Correta: 5->4
        assertEquals(4, simulatorQuestions.get(3).getCurrentDifficulty().getLevel()); // Correta: 5->4
    }

    @Test
    public void testFilterByCurrentDifficulty() {
        // Todas as questões começam no nível 5
        SimulatorRequest requestLevel5 = new SimulatorRequest(5, null, 5);
        SimulatorResponse responseLevel5 = simulatorService.createSimulator(requestLevel5);

        // Deve encontrar questões (todas estão no nível 5)
        assertEquals(5, responseLevel5.getQuestions().size());

        // Tentar filtrar por nível 1 (não deve encontrar nada)
        SimulatorRequest requestLevel1 = new SimulatorRequest(5, null, 1);

        assertThrows(IllegalArgumentException.class, () -> {
            simulatorService.createSimulator(requestLevel1);
        }, "Nenhuma questão encontrada para os critérios especificados");
    }

    @Test
    public void testWarningWhenNotEnoughQuestions() {
        // Solicitar mais questões que o disponível
        SimulatorRequest request = new SimulatorRequest(100, null, null);
        SimulatorResponse response = simulatorService.createSimulator(request);

        // Deve gerar warning
        assertNotNull(response.getWarning());
        assertTrue(response.getWarning().contains("Apenas 5 questões disponíveis"));

        // Deve criar com o máximo disponível (5)
        assertEquals(5, response.getQuestions().size());
    }

    @Test
    public void testNoWarningWhenEnoughQuestions() {
        // Solicitar quantidade normal
        SimulatorRequest request = new SimulatorRequest(3, null, null);
        SimulatorResponse response = simulatorService.createSimulator(request);

        // Não deve gerar warning
        assertNull(response.getWarning());
        assertEquals(3, response.getQuestions().size());
    }

    @Test
    public void testDeleteSimulator() {
        // Criar simulado
        SimulatorRequest request = new SimulatorRequest(2, null, null);
        SimulatorResponse response = simulatorService.createSimulator(request);

        String simulatorId = response.getSimulatorId();

        // Verificar que existe
        assertNotNull(simulatorService.getSimulatorQuestions(simulatorId));

        // Deletar
        simulatorService.deleteSimulator(simulatorId);

        // Verificar que não existe mais
        assertThrows(IllegalArgumentException.class, () -> {
            simulatorService.getSimulatorQuestions(simulatorId);
        });
    }

    @Test
    public void testSubmitAnswersWithInvalidSimulator() {
        Map<Long, Integer> answers = new HashMap<>();
        answers.put(1L, 0);

        AnswerRequest request = new AnswerRequest("invalid-id", answers);

        assertThrows(IllegalArgumentException.class, () -> {
            simulatorService.submitAnswers(request);
        }, "Simulado não encontrado");
    }

    @Test
    public void testCreateSimulatorWithZeroQuestions() {
        SimulatorRequest request = new SimulatorRequest(0, null, null);

        assertThrows(IllegalArgumentException.class, () -> {
            simulatorService.createSimulator(request);
        }, "O número de questões deve ser maior que zero");
    }

    @Test
    public void testCreateSimulatorWithNegativeQuestions() {
        SimulatorRequest request = new SimulatorRequest(-5, null, null);

        assertThrows(IllegalArgumentException.class, () -> {
            simulatorService.createSimulator(request);
        }, "O número de questões deve ser maior que zero");
    }

    @Test
    public void testProgressionPersistsAcrossSimulators() {
        // Criar primeiro simulado e acertar uma questão
        SimulatorRequest request1 = new SimulatorRequest(1, null, null);
        SimulatorResponse response1 = simulatorService.createSimulator(request1);

        Long questionId = response1.getQuestions().get(0).getId();
        Question originalQuestion = questionService.getQuestionById(questionId);

        Map<Long, Integer> answers1 = new HashMap<>();
        answers1.put(questionId, originalQuestion.getCorrectAnswerIndex());

        simulatorService.submitAnswers(new AnswerRequest(response1.getSimulatorId(), answers1));

        // A questão deve estar no nível 4 agora
        assertEquals(4, originalQuestion.getCurrentDifficulty().getLevel());

        // Criar segundo simulado
        SimulatorRequest request2 = new SimulatorRequest(5, null, null);
        SimulatorResponse response2 = simulatorService.createSimulator(request2);

        // Verificar se a mesma questão mantém o nível 4
        for (QuestionResponse qr : response2.getQuestions()) {
            if (qr.getId().equals(questionId)) {
                assertEquals(4, qr.getDifficultyLevel());
            }
        }
    }
}
