package org.douglas.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.douglas.model.DifficultyLevel;
import org.douglas.model.Question;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class QuestionService {

    private final List<Question> questionBank;

    public QuestionService() {
        this.questionBank = new ArrayList<>();
        initializeQuestions();
    }

    private void initializeQuestions() {
        // Banco de Questões - REDUZIDO PARA 5 QUESTÕES

        questionBank.add(new Question(1L,
            "Qual é a palavra-chave usada para herança em Java?",
            List.of("implements", "extends", "inherits", "inherit"),
            1, "Java", DifficultyLevel.NIVEL_2));

        questionBank.add(new Question(2L,
            "Qual método é o ponto de entrada de um programa Java?",
            List.of("start()", "main()", "run()", "execute()"),
            1, "Java", DifficultyLevel.NIVEL_1));

        questionBank.add(new Question(3L,
            "Qual estrutura de dados usa LIFO (Last In, First Out)?",
            List.of("Fila", "Pilha", "Árvore", "Lista"),
            1, "Algoritmos", DifficultyLevel.NIVEL_2));

        questionBank.add(new Question(4L,
            "O que significa SQL?",
            List.of("Simple Query Language", "Structured Query Language",
                    "Standard Question Language", "System Quality Language"),
            1, "Banco de Dados", DifficultyLevel.NIVEL_1));

        questionBank.add(new Question(5L,
            "O que é polimorfismo?",
            List.of("Uma classe ter múltiplos construtores", "Capacidade de um objeto assumir várias formas",
                    "Herança múltipla", "Sobrecarga de operadores"),
            1, "Java", DifficultyLevel.NIVEL_3));
    }

    public List<Question> getAllQuestions() {
        return new ArrayList<>(questionBank);
    }

    public List<Question> getQuestionsByCategory(String category) {
        if (category == null || category.isBlank()) {
            return getAllQuestions();
        }
        return questionBank.stream()
                .filter(q -> q.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public List<Question> getQuestionsByDifficulty(Integer difficultyLevel) {
        if (difficultyLevel == null) {
            return getAllQuestions();
        }
        DifficultyLevel targetLevel = DifficultyLevel.fromLevel(difficultyLevel);
        return questionBank.stream()
                .filter(q -> q.getCurrentDifficulty() == targetLevel)
                .collect(Collectors.toList());
    }

    public List<Question> getQuestionsByCategoryAndDifficulty(String category, Integer difficultyLevel) {
        return questionBank.stream()
                .filter(q -> (category == null || category.isBlank() || q.getCategory().equalsIgnoreCase(category)))
                .filter(q -> (difficultyLevel == null || q.getCurrentDifficulty().getLevel() == difficultyLevel))
                .collect(Collectors.toList());
    }

    public Question getQuestionById(Long id) {
        return questionBank.stream()
                .filter(q -> q.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void addQuestion(Question question) {
        question.setId((long) (questionBank.size() + 1));
        questionBank.add(question);
    }
}
