package org.douglas.model;

import java.util.List;

public class QuestionResponse {
    private Long id;
    private String text;
    private List<String> options;
    private String category;
    private String difficulty;

    public QuestionResponse() {
    }

    public QuestionResponse(Question question) {
        this.id = question.getId();
        this.text = question.getText();
        this.options = question.getOptions();
        this.category = question.getCategory();
        this.difficulty = question.getDifficulty();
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
