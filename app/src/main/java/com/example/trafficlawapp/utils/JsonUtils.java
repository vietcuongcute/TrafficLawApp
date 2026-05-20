package com.example.trafficlawapp.utils;

import android.content.Context;

import com.example.trafficlawapp.model.TrafficSign;
import com.example.trafficlawapp.model.Violation;

import org.json.JSONArray;
import com.example.trafficlawapp.model.Question;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class JsonUtils {

    public static String readAsset(Context context, String fileName) {
        StringBuilder builder = new StringBuilder();

        try {
            InputStream inputStream = context.getAssets().open(fileName);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8)
            );

            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }

            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
            return "[]";
        }

        return builder.toString();
    }
    public static ArrayList<Question> loadQuestions(Context context) {
        ArrayList<Question> list = new ArrayList<>();

        try {
            JSONArray array = new JSONArray(readAsset(context, "questions.json"));

            for (int i = 0; i < array.length(); i++) {
                list.add(new Question(array.getJSONObject(i)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static ArrayList<Violation> loadViolations(Context context) {
        ArrayList<Violation> list = new ArrayList<>();

        try {
            JSONArray array = new JSONArray(readAsset(context, "violations.json"));

            for (int i = 0; i < array.length(); i++) {
                list.add(new Violation(array.getJSONObject(i)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static ArrayList<TrafficSign> loadSigns(Context context) {
        ArrayList<TrafficSign> list = new ArrayList<>();

        try {
            JSONArray array = new JSONArray(readAsset(context, "signs.json"));

            for (int i = 0; i < array.length(); i++) {
                list.add(new TrafficSign(array.getJSONObject(i)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}