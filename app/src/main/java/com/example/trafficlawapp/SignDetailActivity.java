package com.example.trafficlawapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.trafficlawapp.model.TrafficSign;
import com.example.trafficlawapp.utils.JsonUtils;

import java.util.ArrayList;

public class SignDetailActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_detail);

        int id = getIntent().getIntExtra("id", -1);

        ArrayList<TrafficSign> list = JsonUtils.loadSigns(this);
        TrafficSign item = null;

        for (TrafficSign s : list) {
            if (s.getId() == id) {
                item = s;
                break;
            }
        }

        if (item == null) {
            finish();
            return;
        }

        ImageView imgSign = findViewById(R.id.imgSign);

        int imageId = getResources().getIdentifier(
                item.getImage(),
                "drawable",
                getPackageName()
        );

        if (imageId != 0) {
            imgSign.setImageResource(imageId);
        } else {
            imgSign.setImageResource(R.drawable.ic_sign_placeholder);
        }

        ((TextView) findViewById(R.id.txtName)).setText(item.getName());
        ((TextView) findViewById(R.id.txtType)).setText(item.getType());
        ((TextView) findViewById(R.id.txtMeaning)).setText(item.getMeaning());
        ((TextView) findViewById(R.id.txtNote)).setText(item.getNote());
    }
}