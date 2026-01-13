
package com.example.modul6;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class FinanceTaxFragment extends Fragment {

    public FinanceTaxFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_finance_tax, container, false);

        TextInputEditText etHarga = view.findViewById(R.id.etHarga);
        TextInputEditText etPajak = view.findViewById(R.id.etPajak);
        TextView tvHasil = view.findViewById(R.id.tvResult);
        Button btnHitung = view.findViewById(R.id.btnCalc);
        Button btnReset = view.findViewById(R.id.btnReset);

        btnHitung.setOnClickListener(v -> {
            String h = etHarga.getText() != null ? etHarga.getText().toString().trim() : "";
            String p = etPajak.getText() != null ? etPajak.getText().toString().trim() : "";

            if (TextUtils.isEmpty(h)) { etHarga.setError("Harga wajib"); etHarga.requestFocus(); return; }
            if (TextUtils.isEmpty(p)) { etPajak.setError("Pajak wajib"); etPajak.requestFocus(); return; }

            try {
                double harga = Double.parseDouble(h);
                double pajak = Double.parseDouble(p);

                if (harga < 0 || pajak < 0) {
                    Toast.makeText(requireContext(), "Input tidak boleh negatif", Toast.LENGTH_SHORT).show();
                    return;
                }

                double nilaiPajak = harga * (pajak / 100.0);
                double total = harga + nilaiPajak;

                tvHasil.setText(String.format(Locale.getDefault(),
                        "Harga: Rp %.0f\nPajak: %.2f%%\nNilai Pajak: Rp %.0f\nTotal: Rp %.0f",
                        harga, pajak, nilaiPajak, total));
            } catch (NumberFormatException e) {
                Toast.makeText(requireContext(), "Input tidak valid", Toast.LENGTH_SHORT).show();
            }
        });

        btnReset.setOnClickListener(v -> {
            etHarga.setText("");
            etPajak.setText("");
            tvHasil.setText("Hasil: -");
            etHarga.requestFocus();
        });

        return view;
    }
}
