package org.douglas;

import org.douglas.model.*;
import org.douglas.service.QuestionService;
import org.douglas.service.SimulatorService;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Aplicação de console para testar o sistema de simulados
 * Execute esta classe para ver o simulador em ação!
 */
public class SimuladorConsoleApp {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("  SISTEMA DE SIMULADOS - JCP-21");
        System.out.println("  Sistema com 5 Níveis de Dificuldade Progressivos");
        System.out.println("=".repeat(60));

        QuestionService questionService = new QuestionService();
        SimulatorService simulatorService = new SimulatorService();

        // Injetar manualmente o questionService no simulatorService
        try {
            var field = SimulatorService.class.getDeclaredField("questionService");
            field.setAccessible(true);
            field.set(simulatorService, questionService);
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("\nCategorias disponíveis:");
        System.out.println("1. Java");
        System.out.println("2. Algoritmos");
        System.out.println("3. Banco de Dados");
        System.out.println("4. Todas");
        System.out.print("\nEscolha uma categoria (1-4): ");
        int catChoice = scanner.nextInt();
        scanner.nextLine(); // Consumir newline

        String category = switch (catChoice) {
            case 1 -> "Java";
            case 2 -> "Algoritmos";
            case 3 -> "Banco de Dados";
            default -> null;
        };

        System.out.println("\nNíveis de dificuldade ATUAIS (após progressão):");
        System.out.println("⚠️  Atenção: Todas as questões COMEÇAM no Nível 5!");
        System.out.println("⚠️  Este filtro busca questões que JÁ PROGREDIRAM para esse nível.");
        System.out.println("1. Nível 1 - Muito Fácil (após 4 acertos)");
        System.out.println("2. Nível 2 - Fácil (após 3 acertos)");
        System.out.println("3. Nível 3 - Médio (após 2 acertos)");
        System.out.println("4. Nível 4 - Difícil (após 1 acerto)");
        System.out.println("5. Nível 5 - Muito Difícil (inicial)");
        System.out.println("6. Todos os Níveis");
        System.out.print("\nEscolha a dificuldade (1-6): ");
        int diffChoice = scanner.nextInt();
        scanner.nextLine(); // Consumir newline

        Integer difficultyLevel = switch (diffChoice) {
            case 1 -> 1;
            case 2 -> 2;
            case 3 -> 3;
            case 4 -> 4;
            case 5 -> 5;
            default -> null;
        };

        System.out.print("\nQuantas questões deseja no simulado? ");
        int numQuestions = scanner.nextInt();
        scanner.nextLine(); // Consumir newline

        System.out.println("\n" + "⭐".repeat(30));
        System.out.println("⭐ SISTEMA DE PROGRESSÃO DE DIFICULDADE:");
        System.out.println("⭐ • Todas as questões começam no Nível 5 (Muito Difícil)");
        System.out.println("⭐ • ✅ A cada ACERTO, a dificuldade DIMINUI um nível!");
        System.out.println("⭐ • ❌ A cada ERRO, a dificuldade AUMENTA um nível!");
        System.out.println("⭐ • Quanto mais você acerta, mais fácil fica!");
        System.out.println("⭐".repeat(30));

        // Criar o simulado
        SimulatorRequest request = new SimulatorRequest(numQuestions, category, difficultyLevel);
        SimulatorResponse simulator;

        try {
            simulator = simulatorService.createSimulator(request);
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Erro: " + e.getMessage());
            scanner.close();
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("  SIMULADO CRIADO - ID: " + simulator.getSimulatorId());
        System.out.println("  Total de questões: " + simulator.getNumberOfQuestions());
        System.out.println("=".repeat(60));

        // Mostrar alerta se houver
        if (simulator.getWarning() != null && !simulator.getWarning().isEmpty()) {
            System.out.println("\n" + simulator.getWarning());
            System.out.println();
        }

        // Apresentar as questões e coletar respostas
        Map<Long, Integer> answers = new HashMap<>();

        for (int i = 0; i < simulator.getQuestions().size(); i++) {
            QuestionResponse question = simulator.getQuestions().get(i);

            System.out.println("\n📝 Questão " + (i + 1) + " de " + simulator.getNumberOfQuestions());
            System.out.println("Categoria: " + question.getCategory());
            System.out.println("Dificuldade Base: " + question.getBaseDifficulty());
            System.out.println("Dificuldade Atual: " + question.getDifficulty() + " (Nível " + question.getDifficultyLevel() + ")");
            System.out.println("\n" + question.getText());

            for (int j = 0; j < question.getOptions().size(); j++) {
                System.out.println("  " + j + ") " + question.getOptions().get(j));
            }

            System.out.print("\nSua resposta (0-" + (question.getOptions().size() - 1) + "): ");
            int answer = scanner.nextInt();
            scanner.nextLine(); // Consumir newline

            answers.put(question.getId(), answer);
        }

        // Submeter as respostas
        AnswerRequest answerRequest = new AnswerRequest(simulator.getSimulatorId(), answers);
        ResultResponse result = simulatorService.submitAnswers(answerRequest);

        // Mostrar o resultado
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  RESULTADO DO SIMULADO");
        System.out.println("=".repeat(60));
        System.out.println("\n📊 Estatísticas:");
        System.out.println("   Total de questões: " + result.getTotalQuestions());
        System.out.println("   ✅ Acertos: " + result.getCorrectAnswers());
        System.out.println("   ❌ Erros: " + result.getWrongAnswers());
        System.out.printf("   📈 Pontuação: %.1f%%\n", result.getScorePercentage());

        // Mostrar detalhes de cada questão
        System.out.println("\n📋 Detalhes por questão:");
        for (int i = 0; i < simulator.getQuestions().size(); i++) {
            QuestionResponse question = simulator.getQuestions().get(i);
            Boolean correct = result.getQuestionResults().get(question.getId());

            String status = correct ? "✅ CORRETA" : "❌ INCORRETA";
            System.out.println("\n   Questão " + (i + 1) + ": " + status);
            System.out.println("   " + question.getText());
        }

        // Avaliação final
        System.out.println("\n" + "=".repeat(60));
        double score = result.getScorePercentage();
        if (score >= 90) {
            System.out.println("   🏆 EXCELENTE! Parabéns!");
        } else if (score >= 70) {
            System.out.println("   👍 MUITO BOM! Continue assim!");
        } else if (score >= 50) {
            System.out.println("   📚 BOM! Mas ainda pode melhorar!");
        } else {
            System.out.println("   💪 Continue estudando! Você vai conseguir!");
        }
        System.out.println("\n   💡 Dica: Com cada acerto, as próximas questões ficam mais fáceis!");
        System.out.println("=".repeat(60));

        scanner.close();
    }
}
