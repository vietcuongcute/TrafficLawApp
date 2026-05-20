package com.example.trafficlawapp;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.trafficlawapp.model.Question;
import com.example.trafficlawapp.utils.JsonUtils;

import java.util.ArrayList;

public class QuestionDetailActivity extends Activity {

    TextView txtA, txtB, txtC, txtD;
    TextView txtCorrect, txtExplanation, txtResultTitle;
    TextView btnBack, btnNext;
    LinearLayout layoutButtons;

    ArrayList<Question> questionList;
    Question currentQuestion;

    boolean answered = false;

    int currentIndex = 0;

    int normalTextColor = Color.parseColor("#172033");
    int correctColor = Color.parseColor("#2E7D32");
    int wrongColor = Color.parseColor("#D32F2F");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question_detail);

        int id = getIntent().getIntExtra("id", -1);

        questionList = JsonUtils.loadQuestions(this);

        for (int i = 0; i < questionList.size(); i++) {
            if (questionList.get(i).getId() == id) {
                currentIndex = i;
                break;
            }
        }

        initViews();
        loadQuestion(currentIndex);
    }

    private void initViews() {
        txtA = findViewById(R.id.txtA);
        txtB = findViewById(R.id.txtB);
        txtC = findViewById(R.id.txtC);
        txtD = findViewById(R.id.txtD);

        txtResultTitle = findViewById(R.id.txtResultTitle);
        txtCorrect = findViewById(R.id.txtCorrect);
        txtExplanation = findViewById(R.id.txtExplanation);

        layoutButtons = findViewById(R.id.layoutButtons);
        btnBack = findViewById(R.id.btnBack);
        btnNext = findViewById(R.id.btnNext);

        txtA.setOnClickListener(v -> checkAnswer("A"));
        txtB.setOnClickListener(v -> checkAnswer("B"));
        txtC.setOnClickListener(v -> checkAnswer("C"));
        txtD.setOnClickListener(v -> checkAnswer("D"));

        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(QuestionDetailActivity.this, QuestionListActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        btnNext.setOnClickListener(v -> goToNextQuestion());
    }

    private void loadQuestion(int index) {
        if (questionList == null || questionList.size() == 0) {
            finish();
            return;
        }

        currentQuestion = questionList.get(index);
        answered = false;

        ((TextView) findViewById(R.id.txtQuestion)).setText(currentQuestion.getQuestion());

        txtA.setText("A. " + currentQuestion.getAnswerA());
        txtB.setText("B. " + currentQuestion.getAnswerB());
        txtC.setText("C. " + currentQuestion.getAnswerC());
        txtD.setText("D. " + currentQuestion.getAnswerD());

        resetAnswerColors();
        hideResult();

        if (currentIndex == questionList.size() - 1) {
            btnNext.setText("Hoàn thành");
        } else {
            btnNext.setText("Câu tiếp theo");
        }
    }

    private void checkAnswer(String selectedAnswer) {
        if (answered) {
            return;
        }

        answered = true;

        String correctAnswer = currentQuestion.getCorrect();

        resetAnswerColors();

        TextView selectedView = getAnswerView(selectedAnswer);
        TextView correctView = getAnswerView(correctAnswer);

        if (selectedAnswer.equalsIgnoreCase(correctAnswer)) {
            selectedView.setTextColor(correctColor);
            txtResultTitle.setText("Bạn đã chọn đúng!");
            txtResultTitle.setTextColor(correctColor);
        } else {
            selectedView.setTextColor(wrongColor);
            correctView.setTextColor(correctColor);
            txtResultTitle.setText("Bạn đã chọn sai!");
            txtResultTitle.setTextColor(wrongColor);
        }

        txtCorrect.setText("Đáp án đúng: " + correctAnswer);
        txtExplanation.setText("Giải thích: " + currentQuestion.getExplanation());

        showResult();
    }

    private void goToNextQuestion() {
        if (!answered) {
            txtResultTitle.setText("Bạn cần chọn đáp án trước!");
            txtResultTitle.setTextColor(Color.parseColor("#F57C00"));
            txtResultTitle.setVisibility(View.VISIBLE);
            return;
        }

        if (currentIndex < questionList.size() - 1) {
            currentIndex++;
            loadQuestion(currentIndex);
        } else {
            Intent intent = new Intent(QuestionDetailActivity.this, QuestionListActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        }
    }

    private TextView getAnswerView(String answer) {
        if (answer.equalsIgnoreCase("A")) {
            return txtA;
        } else if (answer.equalsIgnoreCase("B")) {
            return txtB;
        } else if (answer.equalsIgnoreCase("C")) {
            return txtC;
        } else {
            return txtD;
        }
    }

    private void resetAnswerColors() {
        txtA.setTextColor(normalTextColor);
        txtB.setTextColor(normalTextColor);
        txtC.setTextColor(normalTextColor);
        txtD.setTextColor(normalTextColor);
    }

    private void hideResult() {
        txtResultTitle.setVisibility(View.GONE);
        txtCorrect.setVisibility(View.GONE);
        txtExplanation.setVisibility(View.GONE);
        layoutButtons.setVisibility(View.GONE);
    }

    private void showResult() {
        txtResultTitle.setVisibility(View.VISIBLE);
        txtCorrect.setVisibility(View.VISIBLE);
        txtExplanation.setVisibility(View.VISIBLE);
        layoutButtons.setVisibility(View.VISIBLE);
    }
}