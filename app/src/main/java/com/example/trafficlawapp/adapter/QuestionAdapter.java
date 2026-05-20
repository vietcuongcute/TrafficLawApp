package com.example.trafficlawapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.trafficlawapp.R;
import com.example.trafficlawapp.model.Question;

import java.util.ArrayList;

public class QuestionAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Question> data;

    public QuestionAdapter(Context context, ArrayList<Question> data) {
        this.context = context;
        this.data = data;
    }

    @Override
    public int getCount() {
        return data.size();
    }

    @Override
    public Object getItem(int position) {
        return data.get(position);
    }

    @Override
    public long getItemId(int position) {
        return data.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_question, parent, false);

            holder = new ViewHolder();
            holder.txtNumber = convertView.findViewById(R.id.txtNumber);
            holder.txtQuestion = convertView.findViewById(R.id.txtQuestion);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Question item = data.get(position);

        holder.txtNumber.setText("Câu " + item.getId());
        holder.txtQuestion.setText(item.getQuestion());

        return convertView;
    }

    static class ViewHolder {
        TextView txtNumber, txtQuestion;
    }
}