package org.douglas.model;

public class SimulatorRequest {
    private int numberOfQuestions;
    private String category;
    private Integer difficultyLevel; // Agora é 1-5 (opcional)

    public SimulatorRequest() {
    }

    public SimulatorRequest(int numberOfQuestions, String category, Integer difficultyLevel) {
        this.numberOfQuestions = numberOfQuestions;
        this.category = category;
        this.difficultyLevel = difficultyLevel;
    }

    public int getNumberOfQuestions() {
        return numberOfQuestions;
    }

    public void setNumberOfQuestions(int numberOfQuestions) {
        this.numberOfQuestions = numberOfQuestions;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(Integer difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }
}
