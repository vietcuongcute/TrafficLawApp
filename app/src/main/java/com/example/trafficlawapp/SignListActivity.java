package com.example.trafficlawapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.trafficlawapp.adapter.SignAdapter;
import com.example.trafficlawapp.model.TrafficSign;
import com.example.trafficlawapp.utils.JsonUtils;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class SignListActivity extends Activity {

    private ArrayList<TrafficSign> allSigns;
    private ArrayList<TrafficSign> shownSigns;
    private SignAdapter adapter;

    private String selectedType = "Tất cả";
    private final String[] types = {
            "Tất cả",
            "Biển cấm",
            "Biển nguy hiểm",
            "Biển hiệu lệnh",
            "Biển chỉ dẫn"
    };

    EditText edtSearch;
    TextView txtCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_list);

        ListView listView = findViewById(R.id.listSigns);
        edtSearch = findViewById(R.id.edtSearch);
        txtCount = findViewById(R.id.txtCount);
        Spinner spinnerType = findViewById(R.id.spinnerType);

        allSigns = JsonUtils.loadSigns(this);
        shownSigns = new ArrayList<>(allSigns);

        adapter = new SignAdapter(this, shownSigns);
        listView.setAdapter(adapter);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                types
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(spinnerAdapter);

        spinnerType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedType = types[position];
                filterData();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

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
            TrafficSign item = shownSigns.get(position);

            Intent intent = new Intent(SignListActivity.this, SignDetailActivity.class);
            intent.putExtra("id", item.getId());
            startActivity(intent);
        });

        updateCount();
    }

    private void filterData() {
        shownSigns.clear();

        String keyword = removeAccent(edtSearch.getText().toString().toLowerCase());

        for (TrafficSign item : allSigns) {
            String content = item.getName() + " " + item.getType() + " " + item.getMeaning();
            content = removeAccent(content.toLowerCase());

            boolean matchKeyword = content.contains(keyword);
            boolean matchType = selectedType.equals("Tất cả") || item.getType().equalsIgnoreCase(selectedType);

            if (matchKeyword && matchType) {
                shownSigns.add(item);
            }
        }

        adapter.notifyDataSetChanged();
        updateCount();
    }

    private void updateCount() {
        txtCount.setText(shownSigns.size() + " biển báo");
    }

    private String removeAccent(String text) {
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(normalized).replaceAll("")
                .replace("đ", "d")
                .replace("Đ", "D");
    }
}