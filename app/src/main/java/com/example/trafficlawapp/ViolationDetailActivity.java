package com.example.trafficlawapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import com.example.trafficlawapp.model.Violation;
import com.example.trafficlawapp.utils.JsonUtils;

import java.util.ArrayList;

public class ViolationDetailActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_violation_detail);

        int id = getIntent().getIntExtra("id", -1);

        ArrayList<Violation> list = JsonUtils.loadViolations(this);
        Violation item = null;

        for (Violation v : list) {
            if (v.getId() == id) {
                item = v;
                break;
            }
        }

        if (item == null) {
            finish();
            return;
        }

        ((TextView) findViewById(R.id.txtTitle)).setText(item.getTitle());
        ((TextView) findViewById(R.id.txtVehicle)).setText(item.getVehicle());
        ((TextView) findViewById(R.id.txtCategory)).setText(item.getCategory());
        ((TextView) findViewById(R.id.txtFine)).setText(item.getFine());
        ((TextView) findViewById(R.id.txtPoints)).setText(item.getPoints());
        ((TextView) findViewById(R.id.txtLaw)).setText(item.getLaw());
        ((TextView) findViewById(R.id.txtDescription)).setText(item.getDescription());
        ((TextView) findViewById(R.id.txtSeverity)).setText(item.getSeverity());
    }
}