package com.example.trafficlawapp.model;

import org.json.JSONObject;

public class Question {
    private int id;
    private String question;
    private String answerA;
    private String answerB;
    private String answerC;
    private String answerD;
    private String correct;
    private String explanation;

    public Question(JSONObject obj) {
        id = obj.optInt("id");
        question = obj.optString("question");
        answerA = obj.optString("answerA");
        answerB = obj.optString("answerB");
        answerC = obj.optString("answerC");
        answerD = obj.optString("answerD");
        correct = obj.optString("correct");
        explanation = obj.optString("explanation");
    }

    public int getId() { return id; }
    public String getQuestion() { return question; }
    public String getAnswerA() { return answerA; }
    public String getAnswerB() { return answerB; }
    public String getAnswerC() { return answerC; }
    public String getAnswerD() { return answerD; }
    public String getCorrect() { return correct; }
    public String getExplanation() { return explanation; }
}