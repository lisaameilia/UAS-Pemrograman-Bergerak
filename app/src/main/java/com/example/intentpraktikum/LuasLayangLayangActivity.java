package com.example.intentpraktikum;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class LuasLayangLayangActivity extends AppCompatActivity {

    private EditText etD1, etD2;
    private TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_luas_layang_layang);

        etD1 = findViewById(R.id.etD1);
        etD2 = findViewById(R.id.etD2);
        tvHasil = findViewById(R.id.tvHasil);

        Button btnHitung = findViewById(R.id.btnHitung);
        Button btnReset = findViewById(R.id.btnReset);

        btnHitung.setOnClickListener(v -> hitungLuas());
        btnReset.setOnClickListener(v -> resetForm());
    }

    private void hitungLuas() {
        String d1Str = etD1.getText().toString().trim();
        String d2Str = etD2.getText().toString().trim();

        if (TextUtils.isEmpty(d1Str)) {
            etD1.setError("Diagonal 1 wajib diisi");
            etD1.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(d2Str)) {
            etD2.setError("Diagonal 2 wajib diisi");
            etD2.requestFocus();
            return;
        }

        try {
            double d1 = Double.parseDouble(d1Str);
            double d2 = Double.parseDouble(d2Str);

            if (d1 <= 0 || d2 <= 0) {
                Toast.makeText(this, "Diagonal harus > 0", Toast.LENGTH_SHORT).show();
                return;
            }

            double luas = 0.5 * d1 * d2;
            tvHasil.setText(String.format(Locale.getDefault(), "Luas = %.2f", luas));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input tidak valid. Gunakan angka.", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetForm() {
        etD1.setText("");
        etD2.setText("");
        tvHasil.setText("Luas = -");
        etD1.requestFocus();
    }
}
