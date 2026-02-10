package com.example.listycitylab3;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity
        implements AddCityFragment.AddCityDialogListener {

    private ArrayList<City> dataList;
    private ListView cityList;
    private CityArrayAdapter cityAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Starter data (same idea as the lab)
        String[] cities = {"Edmonton", "Vancouver", "Toronto", "Hamilton", "Denver", "Los Angeles"};
        String[] provinces = {"AB", "BC", "ON", "ON", "CO", "CA"};

        dataList = new ArrayList<>();
        for (int i = 0; i < cities.length; i++) {
            dataList.add(new City(cities[i], provinces[i]));
        }

        cityList = findViewById(R.id.city_list);
        cityAdapter = new CityArrayAdapter(this, dataList);
        cityList.setAdapter(cityAdapter);

        // ✅ PART 3 ADD: Tap a row to edit that city
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            City clickedCity = dataList.get(position);

            AddCityFragment fragment = AddCityFragment.newInstance(clickedCity, position);
            fragment.show(getSupportFragmentManager(), "EDIT_CITY");
        });

        // ✅ PART 3 ADD: FAB opens dialog to add a new city
        FloatingActionButton addCityButton = findViewById(R.id.button_add_city);
        addCityButton.setOnClickListener(v -> {
            AddCityFragment fragment = new AddCityFragment();
            fragment.show(getSupportFragmentManager(), "ADD_CITY");
        });
    }

    // Called when user presses OK in "Add" mode
    @Override
    public void addCity(City city) {
        dataList.add(city);
        cityAdapter.notifyDataSetChanged();
    }

    // Called when user presses OK in "Edit" mode
    @Override
    public void editCity(City city, int position) {
        // If you edited the same object, this set() is optional,
        // but it's fine and keeps it explicit.
        dataList.set(position, city);
        cityAdapter.notifyDataSetChanged();
    }
}
