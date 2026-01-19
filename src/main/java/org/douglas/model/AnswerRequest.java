package org.douglas.model;

import java.util.Map;

public class AnswerRequest {
    private String simulatorId;
    private Map<Long, Integer> answers; // questionId -> selectedAnswerIndex

    public AnswerRequest() {
    }

    public AnswerRequest(String simulatorId, Map<Long, Integer> answers) {
        this.simulatorId = simulatorId;
        this.answers = answers;
    }

    public String getSimulatorId() {
        return simulatorId;
    }

    public void setSimulatorId(String simulatorId) {
        this.simulatorId = simulatorId;
    }

    public Map<Long, Integer> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<Long, Integer> answers) {
        this.answers = answers;
    }
}
