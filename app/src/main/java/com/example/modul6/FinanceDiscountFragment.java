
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

public class FinanceDiscountFragment extends Fragment {

    public FinanceDiscountFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_finance_discount, container, false);

        TextInputEditText etHarga = view.findViewById(R.id.etHarga);
        TextInputEditText etDiskon = view.findViewById(R.id.etDiskon);
        TextView tvHasil = view.findViewById(R.id.tvResult);
        Button btnHitung = view.findViewById(R.id.btnCalc);
        Button btnReset = view.findViewById(R.id.btnReset);

        btnHitung.setOnClickListener(v -> {
            String h = etHarga.getText() != null ? etHarga.getText().toString().trim() : "";
            String d = etDiskon.getText() != null ? etDiskon.getText().toString().trim() : "";

            if (TextUtils.isEmpty(h)) { etHarga.setError("Harga wajib"); etHarga.requestFocus(); return; }
            if (TextUtils.isEmpty(d)) { etDiskon.setError("Diskon wajib"); etDiskon.requestFocus(); return; }

            try {
                double harga = Double.parseDouble(h);
                double diskon = Double.parseDouble(d);

                if (harga < 0 || diskon < 0) {
                    Toast.makeText(requireContext(), "Input tidak boleh negatif", Toast.LENGTH_SHORT).show();
                    return;
                }

                double potongan = harga * (diskon / 100.0);
                double total = harga - potongan;

                tvHasil.setText(String.format(Locale.getDefault(),
                        "Harga Awal: Rp %.0f\nDiskon: %.2f%%\nPotongan: Rp %.0f\nTotal: Rp %.0f",
                        harga, diskon, potongan, total));
            } catch (NumberFormatException e) {
                Toast.makeText(requireContext(), "Input tidak valid", Toast.LENGTH_SHORT).show();
            }
        });

        btnReset.setOnClickListener(v -> {
            etHarga.setText("");
            etDiskon.setText("");
            tvHasil.setText("Hasil: -");
            etHarga.requestFocus();
        });

        return view;
    }
}
