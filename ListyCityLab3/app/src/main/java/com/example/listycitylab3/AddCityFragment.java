package com.example.listycitylab3;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class AddCityFragment extends DialogFragment {

    private static final String ARG_CITY = "city";
    private static final String ARG_POS  = "pos";

    interface AddCityDialogListener {
        void addCity(City city);
        void editCity(City city, int position);
    }

    private AddCityDialogListener listener;

    // ✅ Preferred pattern: newInstance for editing
    public static AddCityFragment newInstance(City city, int position) {
        Bundle args = new Bundle();
        args.putSerializable(ARG_CITY, city);
        args.putInt(ARG_POS, position);

        AddCityFragment fragment = new AddCityFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof AddCityDialogListener) {
            listener = (AddCityDialogListener) context;
        } else {
            throw new RuntimeException(context + " must implement AddCityDialogListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

        View view = LayoutInflater.from(getContext())
                .inflate(R.layout.fragment_add_city, null);

        EditText editCityName = view.findViewById(R.id.edit_text_city_text);
        EditText editProvinceName = view.findViewById(R.id.edit_text_province_text);

        Bundle args = getArguments();
        boolean isEdit = (args != null && args.containsKey(ARG_CITY));

        City existingCity = null;
        int position = -1;

        if (isEdit) {
            existingCity = (City) args.getSerializable(ARG_CITY);
            position = args.getInt(ARG_POS, -1);

            if (existingCity != null) {
                editCityName.setText(existingCity.getName());
                editProvinceName.setText(existingCity.getProvince());
            }
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        City finalExistingCity = existingCity;
        int finalPosition = position;

        return builder
                .setView(view)
                .setTitle(isEdit ? "Edit city" : "Add a city")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("OK", (dialog, which) -> {
                    String cityName = editCityName.getText().toString();
                    String provinceName = editProvinceName.getText().toString();

                    if (isEdit && finalExistingCity != null && finalPosition != -1) {
                        // Option A: update existing object
                        finalExistingCity.setName(cityName);
                        finalExistingCity.setProvince(provinceName);
                        listener.editCity(finalExistingCity, finalPosition);
                    } else {
                        // Add new
                        listener.addCity(new City(cityName, provinceName));
                    }
                })
                .create();
    }
}
