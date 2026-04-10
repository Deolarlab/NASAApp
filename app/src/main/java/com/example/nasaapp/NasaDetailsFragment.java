package com.example.nasaapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class NasaDetailsFragment extends Fragment {

    public static final String TITLE = "title";
    public static final String DATE = "date";
    public static final String EXPLANATION = "explanation";
    public static final String URL = "url";

    public NasaDetailsFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_nasa_details, container, false);

        Bundle data = getArguments();
        if (data != null) {
            ((TextView) view.findViewById(R.id.detailsTitle)).setText(data.getString(TITLE, ""));
            ((TextView) view.findViewById(R.id.detailsDate)).setText(data.getString(DATE, ""));
            ((TextView) view.findViewById(R.id.detailsExplanation))
                    .setText(data.getString(EXPLANATION, ""));
            String url = data.getString(URL, "");
            ((TextView) view.findViewById(R.id.detailsUrl))
                    .setText(TextUtils.isEmpty(url) ? "No image URL" : url);
        }

        return view;
    }
}
