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

import com.example.trafficlawapp.adapter.ViolationAdapter;
import com.example.trafficlawapp.model.Violation;
import com.example.trafficlawapp.utils.JsonUtils;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class ViolationListActivity extends Activity {

    private ArrayList<Violation> allViolations;
    private ArrayList<Violation> shownViolations;
    private ViolationAdapter adapter;

    private String selectedVehicle = "Tất cả";
    private final String[] vehicles = {
            "Tất cả",
            "Xe máy",
            "Ô tô",
            "Người đi bộ"
    };

    EditText edtSearch;
    TextView txtCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_violation_list);

        ListView listView = findViewById(R.id.listViolations);
        edtSearch = findViewById(R.id.edtSearch);
        txtCount = findViewById(R.id.txtCount);
        Spinner spinnerVehicle = findViewById(R.id.spinnerVehicle);

        allViolations = JsonUtils.loadViolations(this);
        shownViolations = new ArrayList<>(allViolations);

        adapter = new ViolationAdapter(this, shownViolations);
        listView.setAdapter(adapter);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                vehicles
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerVehicle.setAdapter(spinnerAdapter);

        spinnerVehicle.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedVehicle = vehicles[position];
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
            Violation item = shownViolations.get(position);

            Intent intent = new Intent(ViolationListActivity.this, ViolationDetailActivity.class);
            intent.putExtra("id", item.getId());
            startActivity(intent);
        });

        updateCount();
    }

    private void filterData() {
        shownViolations.clear();

        String keyword = removeAccent(edtSearch.getText().toString().toLowerCase());

        for (Violation item : allViolations) {
            String content = item.getTitle() + " " + item.getVehicle() + " " + item.getCategory() + " " + item.getDescription();
            content = removeAccent(content.toLowerCase());

            boolean matchKeyword = content.contains(keyword);
            boolean matchVehicle = selectedVehicle.equals("Tất cả") || item.getVehicle().equalsIgnoreCase(selectedVehicle);

            if (matchKeyword && matchVehicle) {
                shownViolations.add(item);
            }
        }

        adapter.notifyDataSetChanged();
        updateCount();
    }

    private void updateCount() {
        txtCount.setText(shownViolations.size() + " lỗi vi phạm");
    }

    private String removeAccent(String text) {
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(normalized).replaceAll("")
                .replace("đ", "d")
                .replace("Đ", "D");
    }
}