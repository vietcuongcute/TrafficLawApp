package com.example.trafficlawapp.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.trafficlawapp.R;
import com.example.trafficlawapp.model.Violation;

import java.util.ArrayList;

public class ViolationAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Violation> data;

    public ViolationAdapter(Context context, ArrayList<Violation> data) {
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
            convertView = LayoutInflater.from(context).inflate(R.layout.item_violation, parent, false);

            holder = new ViewHolder();
            holder.txtTitle = convertView.findViewById(R.id.txtTitle);
            holder.txtMeta = convertView.findViewById(R.id.txtMeta);
            holder.txtFine = convertView.findViewById(R.id.txtFine);
            holder.txtSeverity = convertView.findViewById(R.id.txtSeverity);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Violation item = data.get(position);

        holder.txtTitle.setText(item.getTitle());
        holder.txtMeta.setText(item.getVehicle() + " - " + item.getCategory());
        holder.txtFine.setText(item.getFine());
        holder.txtSeverity.setText(item.getSeverity());

        if (item.getSeverity().equalsIgnoreCase("Rất nghiêm trọng")) {
            holder.txtSeverity.setTextColor(Color.parseColor("#D32F2F"));
        } else if (item.getSeverity().equalsIgnoreCase("Nghiêm trọng")) {
            holder.txtSeverity.setTextColor(Color.parseColor("#F57C00"));
        } else {
            holder.txtSeverity.setTextColor(Color.parseColor("#388E3C"));
        }

        return convertView;
    }

    static class ViewHolder {
        TextView txtTitle, txtMeta, txtFine, txtSeverity;
    }
}