package org.douglas.model;

import java.util.List;

public class Question {
    private Long id;
    private String text;
    private List<String> options;
    private int correctAnswerIndex;
    private String category;
    private DifficultyLevel baseDifficulty; // Dificuldade base da questão
    private DifficultyLevel currentDifficulty; // Dificuldade atual (muda com acertos/erros)

    public Question() {
        this.currentDifficulty = DifficultyLevel.getDefault(); // Começa no nível 5
    }

    public Question(Long id, String text, List<String> options, int correctAnswerIndex, String category, DifficultyLevel baseDifficulty) {
        this.id = id;
        this.text = text;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
        this.category = category;
        this.baseDifficulty = baseDifficulty;
        this.currentDifficulty = DifficultyLevel.getDefault(); // Sempre começa no nível 5
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    public void setCorrectAnswerIndex(int correctAnswerIndex) {
        this.correctAnswerIndex = correctAnswerIndex;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public DifficultyLevel getBaseDifficulty() {
        return baseDifficulty;
    }

    public void setBaseDifficulty(DifficultyLevel baseDifficulty) {
        this.baseDifficulty = baseDifficulty;
    }

    public DifficultyLevel getCurrentDifficulty() {
        return currentDifficulty;
    }

    public void setCurrentDifficulty(DifficultyLevel currentDifficulty) {
        this.currentDifficulty = currentDifficulty;
    }

    // Métodos de conveniência
    public void decreaseDifficulty() {
        this.currentDifficulty = this.currentDifficulty.decrease();
    }

    public void increaseDifficulty() {
        this.currentDifficulty = this.currentDifficulty.increase();
    }

    public void resetDifficulty() {
        this.currentDifficulty = DifficultyLevel.getDefault();
    }

    // Compatibilidade com código antigo
    public String getDifficulty() {
        return currentDifficulty != null ? currentDifficulty.toString() : DifficultyLevel.getDefault().toString();
    }

    public void setDifficulty(String difficulty) {
        // Compatibilidade reversa - não usado mais
    }
}
