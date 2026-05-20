package com.example.trafficlawapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.trafficlawapp.R;
import com.example.trafficlawapp.model.TrafficSign;

import java.util.ArrayList;

public class SignAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<TrafficSign> data;

    public SignAdapter(Context context, ArrayList<TrafficSign> data) {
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
            convertView = LayoutInflater.from(context).inflate(R.layout.item_sign, parent, false);

            holder = new ViewHolder();
            holder.imgSign = convertView.findViewById(R.id.imgSign);
            holder.txtName = convertView.findViewById(R.id.txtName);
            holder.txtType = convertView.findViewById(R.id.txtType);
            holder.txtMeaning = convertView.findViewById(R.id.txtMeaning);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        TrafficSign item = data.get(position);

        holder.txtName.setText(item.getName());
        holder.txtType.setText(item.getType());
        holder.txtMeaning.setText(item.getMeaning());

        int imageId = context.getResources().getIdentifier(
                item.getImage(),
                "drawable",
                context.getPackageName()
        );

        if (imageId != 0) {
            holder.imgSign.setImageResource(imageId);
        } else {
            holder.imgSign.setImageResource(R.drawable.ic_sign_placeholder);
        }

        return convertView;
    }

    static class ViewHolder {
        ImageView imgSign;
        TextView txtName, txtType, txtMeaning;
    }
}