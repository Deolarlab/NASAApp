package com.example.nasaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;

public class SavedItemsActivity extends AppCompatActivity {

    private ArrayList<NasaItem> favourites;
    private NasaAdapter adapter;
    private NasaDatabaseHelper dbHelper;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_items);

        listView = findViewById(R.id.savedListView);
        dbHelper = new NasaDatabaseHelper(this);
        favourites = dbHelper.getAllFavourites();
        adapter = new NasaAdapter(this, favourites);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> openDetails(favourites.get(position)));

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            NasaItem selected = favourites.get(position);

            new AlertDialog.Builder(this)
                    .setTitle(R.string.delete_title)
                    .setMessage(getString(R.string.delete_message, selected.getTitle()))
                    .setPositiveButton(R.string.delete_yes, (dialog, which) -> {
                        dbHelper.deleteFavourite(selected.getId());
                        favourites.remove(position);
                        adapter.notifyDataSetChanged();
                        Snackbar.make(listView, R.string.deleted_successfully, Snackbar.LENGTH_LONG).show();
                    })
                    .setNegativeButton(R.string.delete_no, null)
                    .show();

            return true;
        });
    }

    private void openDetails(NasaItem item) {
        Bundle data = new Bundle();
        data.putString(NasaDetailsFragment.TITLE, item.getTitle());
        data.putString(NasaDetailsFragment.DATE, item.getDate());
        data.putString(NasaDetailsFragment.EXPLANATION, item.getExplanation());
        data.putString(NasaDetailsFragment.URL, item.getImageUrl());

        if (findViewById(R.id.savedDetailsFrame) != null) {
            NasaDetailsFragment fragment = new NasaDetailsFragment();
            fragment.setArguments(data);
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.savedDetailsFrame, fragment)
                    .commit();
        } else {
            Intent intent = new Intent(this, NasaDetailsActivity.class);
            intent.putExtras(data);
            startActivity(intent);
        }
    }
}
