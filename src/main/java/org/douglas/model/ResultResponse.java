package org.douglas.model;

import java.util.Map;

public class ResultResponse {
    private String simulatorId;
    private int totalQuestions;
    private int correctAnswers;
    private int wrongAnswers;
    private double scorePercentage;
    private Map<Long, Boolean> questionResults; // questionId -> correct/incorrect

    public ResultResponse() {
    }

    public ResultResponse(String simulatorId, int totalQuestions, int correctAnswers,
                         int wrongAnswers, double scorePercentage, Map<Long, Boolean> questionResults) {
        this.simulatorId = simulatorId;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.wrongAnswers = wrongAnswers;
        this.scorePercentage = scorePercentage;
        this.questionResults = questionResults;
    }

    public String getSimulatorId() {
        return simulatorId;
    }

    public void setSimulatorId(String simulatorId) {
        this.simulatorId = simulatorId;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public void setCorrectAnswers(int correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public int getWrongAnswers() {
        return wrongAnswers;
    }

    public void setWrongAnswers(int wrongAnswers) {
        this.wrongAnswers = wrongAnswers;
    }

    public double getScorePercentage() {
        return scorePercentage;
    }

    public void setScorePercentage(double scorePercentage) {
        this.scorePercentage = scorePercentage;
    }

    public Map<Long, Boolean> getQuestionResults() {
        return questionResults;
    }

    public void setQuestionResults(Map<Long, Boolean> questionResults) {
        this.questionResults = questionResults;
    }
}
