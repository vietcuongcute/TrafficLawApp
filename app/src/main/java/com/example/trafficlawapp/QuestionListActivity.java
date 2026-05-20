package com.example.trafficlawapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.example.trafficlawapp.adapter.QuestionAdapter;
import com.example.trafficlawapp.model.Question;
import com.example.trafficlawapp.utils.JsonUtils;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class QuestionListActivity extends Activity {

    private ArrayList<Question> allQuestions;
    private ArrayList<Question> shownQuestions;
    private QuestionAdapter adapter;

    EditText edtSearch;
    TextView txtCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question_list);

        ListView listView = findViewById(R.id.listQuestions);
        edtSearch = findViewById(R.id.edtSearch);
        txtCount = findViewById(R.id.txtCount);

        allQuestions = JsonUtils.loadQuestions(this);
        shownQuestions = new ArrayList<>(allQuestions);

        adapter = new QuestionAdapter(this, shownQuestions);
        listView.setAdapter(adapter);

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterData();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Question item = shownQuestions.get(position);

            Intent intent = new Intent(QuestionListActivity.this, QuestionDetailActivity.class);
            intent.putExtra("id", item.getId());
            startActivity(intent);
        });

        updateCount();
    }

    private void filterData() {
        shownQuestions.clear();

        String keyword = removeAccent(edtSearch.getText().toString().toLowerCase());

        for (Question item : allQuestions) {
            String content = item.getQuestion()
                    + " " + item.getAnswerA()
                    + " " + item.getAnswerB()
                    + " " + item.getAnswerC()
                    + " " + item.getAnswerD();

            content = removeAccent(content.toLowerCase());

            if (content.contains(keyword)) {
                shownQuestions.add(item);
            }
        }

        adapter.notifyDataSetChanged();
        updateCount();
    }

    private void updateCount() {
        txtCount.setText(shownQuestions.size() + " câu hỏi");
    }

    private String removeAccent(String text) {
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(normalized).replaceAll("")
                .replace("đ", "d")
                .replace("Đ", "D");
    }
}