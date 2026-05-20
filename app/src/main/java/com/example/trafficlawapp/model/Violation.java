package com.example.trafficlawapp.model;

import org.json.JSONObject;

public class Violation {
    private int id;
    private String title;
    private String vehicle;
    private String category;
    private String fine;
    private String points;
    private String law;
    private String description;
    private String severity;

    public Violation(JSONObject obj) {
        id = obj.optInt("id");
        title = obj.optString("title");
        vehicle = obj.optString("vehicle");
        category = obj.optString("category");
        fine = obj.optString("fine");
        points = obj.optString("points");
        law = obj.optString("law");
        description = obj.optString("description");
        severity = obj.optString("severity");
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getVehicle() { return vehicle; }
    public String getCategory() { return category; }
    public String getFine() { return fine; }
    public String getPoints() { return points; }
    public String getLaw() { return law; }
    public String getDescription() { return description; }
    public String getSeverity() { return severity; }
}