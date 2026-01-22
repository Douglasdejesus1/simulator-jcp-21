package org.douglas.model;

import java.util.List;

public class SimulatorResponse {
    private String simulatorId;
    private int numberOfQuestions;
    private List<QuestionResponse> questions;
    private String warning;

    public SimulatorResponse() {
    }

    public SimulatorResponse(String simulatorId, int numberOfQuestions, List<QuestionResponse> questions, String warning) {
        this.simulatorId = simulatorId;
        this.numberOfQuestions = numberOfQuestions;
        this.questions = questions;
        this.warning = warning;
    }

    public String getSimulatorId() {
        return simulatorId;
    }

    public void setSimulatorId(String simulatorId) {
        this.simulatorId = simulatorId;
    }

    public int getNumberOfQuestions() {
        return numberOfQuestions;
    }

    public void setNumberOfQuestions(int numberOfQuestions) {
        this.numberOfQuestions = numberOfQuestions;
    }

    public List<QuestionResponse> getQuestions() {
        return questions;
    }

    public void setQuestions(List<QuestionResponse> questions) {
        this.questions = questions;
    }

    public String getWarning() {
        return warning;
    }

    public void setWarning(String warning) {
        this.warning = warning;
    }
}
