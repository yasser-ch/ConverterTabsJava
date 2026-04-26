package com.example.convertertabsjava;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ThermoFragment extends Fragment {

    private RadioGroup rgThermoDir;
    private RadioButton rbCelsiusToFahr, rbFahrToCelsius;
    private EditText etThermoValue;
    private Button btnThermoConvert;
    private TextView tvThermoResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_thermo, container, false);

        rgThermoDir      = view.findViewById(R.id.rgThermoDir);
        rbCelsiusToFahr  = view.findViewById(R.id.rbCelsiusToFahr);
        rbFahrToCelsius  = view.findViewById(R.id.rbFahrToCelsius);
        etThermoValue    = view.findViewById(R.id.etThermoValue);
        btnThermoConvert = view.findViewById(R.id.btnThermoConvert);
        tvThermoResult   = view.findViewById(R.id.tvThermoResult);

        btnThermoConvert.setOnClickListener(v -> {
            String raw = etThermoValue.getText().toString().trim();
            if (TextUtils.isEmpty(raw)) {
                Toast.makeText(getContext(),
                        "🌿 Entre une valeur d'abord !", Toast.LENGTH_SHORT).show();
                return;
            }

            double input  = Double.parseDouble(raw);
            double output = rbCelsiusToFahr.isChecked()
                    ? (1.8 * input) + 32
                    : (input - 32) / 1.8;

            String unit = rbCelsiusToFahr.isChecked() ? "°F" : "°C";
            tvThermoResult.setText(String.format("%.2f %s", output, unit));
        });

        return view;
    }
}