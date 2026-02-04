package com.example.listcity;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView cityListView;
    Button addCityBtn, deleteCityBtn;

    ArrayList<String> cityList;
    ArrayAdapter<String> cityAdapter;

    int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityListView = findViewById(R.id.cityListView);
        addCityBtn = findViewById(R.id.addCityBtn);
        deleteCityBtn = findViewById(R.id.deleteCityBtn);

        cityList = new ArrayList<>();

        cityAdapter = new ArrayAdapter<>(
                this,
                R.layout.content,
                R.id.cityText,
                cityList
        );

        cityListView.setAdapter(cityAdapter);

        cityListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
        });

        addCityBtn.setOnClickListener(v -> showAddCityDialog());

        deleteCityBtn.setOnClickListener(v -> {
            if (selectedIndex != -1) {
                cityList.remove(selectedIndex);
                cityAdapter.notifyDataSetChanged();
                selectedIndex = -1;
            }
        });
    }

    private void showAddCityDialog() {
        EditText input = new EditText(this);

        new AlertDialog.Builder(this)
                .setTitle("Add City")
                .setMessage("Enter city name")
                .setView(input)
                .setPositiveButton("CONFIRM", (dialog, which) -> {
                    String city = input.getText().toString();
                    if (!city.isEmpty()) {
                        cityList.add(city);
                        cityAdapter.notifyDataSetChanged();
                    }
                })
                .setNegativeButton("CANCEL", null)
                .show();
    }
}
