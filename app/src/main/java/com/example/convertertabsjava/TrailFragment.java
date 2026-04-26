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

public class TrailFragment extends Fragment {

    private RadioGroup rgTrailDir;
    private RadioButton rbKmToMi, rbMiToKm;
    private EditText etTrailValue;
    private Button btnTrailConvert;
    private TextView tvTrailResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_trail, container, false);

        rgTrailDir      = view.findViewById(R.id.rgTrailDir);
        rbKmToMi        = view.findViewById(R.id.rbKmToMi);
        rbMiToKm        = view.findViewById(R.id.rbMiToKm);
        etTrailValue    = view.findViewById(R.id.etTrailValue);
        btnTrailConvert = view.findViewById(R.id.btnTrailConvert);
        tvTrailResult   = view.findViewById(R.id.tvTrailResult);

        btnTrailConvert.setOnClickListener(v -> {
            String raw = etTrailValue.getText().toString().trim();
            if (TextUtils.isEmpty(raw)) {
                Toast.makeText(getContext(),
                        "🌿 Entre une valeur d'abord !", Toast.LENGTH_SHORT).show();
                return;
            }

            double input  = Double.parseDouble(raw);
            double output = rbKmToMi.isChecked()
                    ? input * 0.6214
                    : input / 0.6214;

            String unit = rbKmToMi.isChecked() ? " mi" : " km";
            tvTrailResult.setText(String.format("%.2f%s", output, unit));
        });

        return view;
    }
}