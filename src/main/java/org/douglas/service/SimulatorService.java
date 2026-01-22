package org.douglas.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.douglas.model.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@ApplicationScoped
public class SimulatorService {

    @Inject
    QuestionService questionService;

    private final Map<String, List<Question>> activeSimulators = new ConcurrentHashMap<>();

    public SimulatorResponse createSimulator(SimulatorRequest request) {
        // Validar número de questões
        if (request.getNumberOfQuestions() <= 0) {
            throw new IllegalArgumentException("O número de questões deve ser maior que zero");
        }

        // Buscar questões disponíveis
        List<Question> availableQuestions = questionService.getQuestionsByCategoryAndDifficulty(
                request.getCategory(),
                request.getDifficultyLevel()
        );

        if (availableQuestions.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma questão encontrada para os critérios especificados");
        }

        // Verificar se há menos questões disponíveis que o solicitado
        String warning = null;
        int requestedQuestions = request.getNumberOfQuestions();
        int availableCount = availableQuestions.size();

        if (requestedQuestions > availableCount) {
            warning = String.format("Atenção! Apenas %d questões disponíveis com os filtros selecionados. Simulado gerado com %d questões.",
                    availableCount, availableCount);
        }

        // Selecionar questões aleatórias
        List<Question> selectedQuestions = selectRandomQuestions(
                availableQuestions,
                requestedQuestions
        );

        // Gerar ID único para o simulado
        String simulatorId = UUID.randomUUID().toString();

        // Armazenar o simulado
        activeSimulators.put(simulatorId, selectedQuestions);

        // Converter questões para resposta (sem mostrar a resposta correta)
        List<QuestionResponse> questionResponses = selectedQuestions.stream()
                .map(QuestionResponse::new)
                .collect(Collectors.toList());

        return new SimulatorResponse(simulatorId, selectedQuestions.size(), questionResponses, warning);
    }

    public ResultResponse submitAnswers(AnswerRequest answerRequest) {
        String simulatorId = answerRequest.getSimulatorId();

        if (!activeSimulators.containsKey(simulatorId)) {
            throw new IllegalArgumentException("Simulado não encontrado");
        }

        List<Question> questions = activeSimulators.get(simulatorId);
        Map<Long, Integer> userAnswers = answerRequest.getAnswers();

        int correctAnswers = 0;
        int wrongAnswers = 0;
        Map<Long, Boolean> questionResults = new HashMap<>();

        for (Question question : questions) {
            Long questionId = question.getId();
            Integer userAnswer = userAnswers.get(questionId);

            if (userAnswer != null && userAnswer == question.getCorrectAnswerIndex()) {
                correctAnswers++;
                questionResults.put(questionId, true);
                // A cada acerto, diminui a dificuldade (fica mais fácil)
                question.decreaseDifficulty();
            } else {
                wrongAnswers++;
                questionResults.put(questionId, false);
                // A cada erro, aumenta a dificuldade (fica mais difícil)
                question.increaseDifficulty();
            }
        }

        double scorePercentage = (correctAnswers * 100.0) / questions.size();

        return new ResultResponse(
                simulatorId,
                questions.size(),
                correctAnswers,
                wrongAnswers,
                scorePercentage,
                questionResults
        );
    }

    public List<Question> getSimulatorQuestions(String simulatorId) {
        if (!activeSimulators.containsKey(simulatorId)) {
            throw new IllegalArgumentException("Simulado não encontrado");
        }
        return activeSimulators.get(simulatorId);
    }

    public void deleteSimulator(String simulatorId) {
        activeSimulators.remove(simulatorId);
    }

    private List<Question> selectRandomQuestions(List<Question> questions, int count) {
        List<Question> shuffled = new ArrayList<>(questions);
        Collections.shuffle(shuffled);
        return shuffled.stream()
                .limit(count)
                .collect(Collectors.toList());
    }
}
