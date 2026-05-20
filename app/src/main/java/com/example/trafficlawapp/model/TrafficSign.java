package com.example.trafficlawapp.model;

import org.json.JSONObject;

public class TrafficSign {
    private int id;
    private String name;
    private String type;
    private String image;
    private String meaning;
    private String note;

    public TrafficSign(JSONObject obj) {
        id = obj.optInt("id");
        name = obj.optString("name");
        type = obj.optString("type");
        image = obj.optString("image");
        meaning = obj.optString("meaning");
        note = obj.optString("note");
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getImage() { return image; }
    public String getMeaning() { return meaning; }
    public String getNote() { return note; }
}