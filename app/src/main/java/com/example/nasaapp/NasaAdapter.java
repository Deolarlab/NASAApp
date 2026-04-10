package com.example.nasaapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.List;

public class NasaAdapter extends ArrayAdapter<NasaItem> {

    public NasaAdapter(Context context, List<NasaItem> items) {
        super(context, 0, items);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(R.layout.row_saved_item, parent, false);
        }

        NasaItem item = getItem(position);
        TextView title = row.findViewById(R.id.rowTitle);
        TextView date = row.findViewById(R.id.rowDate);

        if (item != null) {
            title.setText(item.getTitle());
            date.setText(item.getDate());
        }

        return row;
    }
}
