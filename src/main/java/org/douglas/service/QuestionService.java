package org.douglas.service;

import jakarta.enterprise.context.ApplicationScoped;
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
        // Questões de Programação Java
        questionBank.add(new Question(1L,
            "Qual é a palavra-chave usada para herança em Java?",
            List.of("implements", "extends", "inherits", "inherit"),
            1, "Java", "Fácil"));

        questionBank.add(new Question(2L,
            "Qual método é o ponto de entrada de um programa Java?",
            List.of("start()", "main()", "run()", "execute()"),
            1, "Java", "Fácil"));

        questionBank.add(new Question(3L,
            "O que significa JVM?",
            List.of("Java Variable Machine", "Java Virtual Machine", "Java Version Manager", "Java Visual Module"),
            1, "Java", "Fácil"));

        questionBank.add(new Question(4L,
            "Qual dos seguintes NÃO é um tipo primitivo em Java?",
            List.of("int", "boolean", "String", "double"),
            2, "Java", "Médio"));

        questionBank.add(new Question(5L,
            "O que é polimorfismo?",
            List.of("Uma classe ter múltiplos construtores", "Capacidade de um objeto assumir várias formas",
                    "Herança múltipla", "Sobrecarga de operadores"),
            1, "Java", "Médio"));

        questionBank.add(new Question(6L,
            "Qual é a diferença entre == e equals() em Java?",
            List.of("Não há diferença", "== compara referências, equals() compara conteúdo",
                    "== é mais rápido", "equals() só funciona com Strings"),
            1, "Java", "Médio"));

        questionBank.add(new Question(7L,
            "O que é uma interface em Java?",
            List.of("Uma classe abstrata", "Um contrato que define métodos sem implementação",
                    "Uma classe final", "Um tipo de herança"),
            1, "Java", "Médio"));

        questionBank.add(new Question(8L,
            "Qual palavra-chave é usada para prevenir herança de uma classe?",
            List.of("static", "final", "abstract", "private"),
            1, "Java", "Difícil"));

        questionBank.add(new Question(9L,
            "O que são Streams em Java 8?",
            List.of("Classes para I/O", "Sequências de elementos que suportam operações funcionais",
                    "Threads leves", "Conexões de rede"),
            1, "Java", "Difícil"));

        questionBank.add(new Question(10L,
            "O que é o Garbage Collector em Java?",
            List.of("Um programa que remove arquivos temporários", "Um processo automático de gerenciamento de memória",
                    "Uma ferramenta de debug", "Um compilador"),
            1, "Java", "Médio"));

        // Questões de Algoritmos
        questionBank.add(new Question(11L,
            "Qual é a complexidade temporal do algoritmo de busca binária?",
            List.of("O(n)", "O(log n)", "O(n²)", "O(1)"),
            1, "Algoritmos", "Médio"));

        questionBank.add(new Question(12L,
            "O que é um algoritmo de ordenação estável?",
            List.of("Que nunca falha", "Que mantém a ordem relativa de elementos iguais",
                    "Que é mais rápido", "Que usa menos memória"),
            1, "Algoritmos", "Médio"));

        questionBank.add(new Question(13L,
            "Qual estrutura de dados usa LIFO (Last In, First Out)?",
            List.of("Fila", "Pilha", "Árvore", "Lista"),
            1, "Algoritmos", "Fácil"));

        questionBank.add(new Question(14L,
            "Qual é a complexidade de tempo para inserir um elemento no final de um ArrayList?",
            List.of("O(1) amortizado", "O(n)", "O(log n)", "O(n²)"),
            0, "Algoritmos", "Médio"));

        questionBank.add(new Question(15L,
            "O que é uma árvore binária de busca?",
            List.of("Uma árvore com no máximo dois nós", "Uma árvore onde o filho esquerdo é menor e o direito é maior",
                    "Uma árvore balanceada", "Uma árvore com altura 2"),
            1, "Algoritmos", "Médio"));

        // Questões de Banco de Dados
        questionBank.add(new Question(16L,
            "O que significa SQL?",
            List.of("Simple Query Language", "Structured Query Language",
                    "Standard Question Language", "System Quality Language"),
            1, "Banco de Dados", "Fácil"));

        questionBank.add(new Question(17L,
            "Qual comando SQL é usado para recuperar dados?",
            List.of("GET", "FETCH", "SELECT", "RETRIEVE"),
            2, "Banco de Dados", "Fácil"));

        questionBank.add(new Question(18L,
            "O que é uma chave primária?",
            List.of("A primeira coluna da tabela", "Um identificador único para cada registro",
                    "Uma senha", "Um índice"),
            1, "Banco de Dados", "Fácil"));

        questionBank.add(new Question(19L,
            "O que é normalização de banco de dados?",
            List.of("Processo de organizar dados para reduzir redundância", "Backup de dados",
                    "Criptografia", "Compressão de dados"),
            0, "Banco de Dados", "Médio"));

        questionBank.add(new Question(20L,
            "O que é uma transação ACID?",
            List.of("Um tipo de backup", "Propriedades de transações: Atomicidade, Consistência, Isolamento, Durabilidade",
                    "Um banco de dados específico", "Uma linguagem de query"),
            1, "Banco de Dados", "Difícil"));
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

    public List<Question> getQuestionsByDifficulty(String difficulty) {
        if (difficulty == null || difficulty.isBlank()) {
            return getAllQuestions();
        }
        return questionBank.stream()
                .filter(q -> q.getDifficulty().equalsIgnoreCase(difficulty))
                .collect(Collectors.toList());
    }

    public List<Question> getQuestionsByCategoryAndDifficulty(String category, String difficulty) {
        return questionBank.stream()
                .filter(q -> (category == null || category.isBlank() || q.getCategory().equalsIgnoreCase(category)))
                .filter(q -> (difficulty == null || difficulty.isBlank() || q.getDifficulty().equalsIgnoreCase(difficulty)))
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
