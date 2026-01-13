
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

public class FinanceInstallmentFragment extends Fragment {

    public FinanceInstallmentFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_finance_installment, container, false);

        TextInputEditText etTotal = view.findViewById(R.id.etTotal);
        TextInputEditText etBulan = view.findViewById(R.id.etBulan);
        TextView tvHasil = view.findViewById(R.id.tvResult);
        Button btnHitung = view.findViewById(R.id.btnCalc);
        Button btnReset = view.findViewById(R.id.btnReset);

        btnHitung.setOnClickListener(v -> {
            String t = etTotal.getText() != null ? etTotal.getText().toString().trim() : "";
            String b = etBulan.getText() != null ? etBulan.getText().toString().trim() : "";

            if (TextUtils.isEmpty(t)) { etTotal.setError("Total wajib"); etTotal.requestFocus(); return; }
            if (TextUtils.isEmpty(b)) { etBulan.setError("Bulan wajib"); etBulan.requestFocus(); return; }

            try {
                double total = Double.parseDouble(t);
                int bulan = Integer.parseInt(b);

                if (total < 0 || bulan <= 0) {
                    Toast.makeText(requireContext(), "Total >= 0 dan bulan > 0", Toast.LENGTH_SHORT).show();
                    return;
                }

                double perBulan = total / bulan;

                tvHasil.setText(String.format(Locale.getDefault(),
                        "Total: Rp %.0f\nTenor: %d bulan\nCicilan/bulan: Rp %.0f",
                        total, bulan, perBulan));
            } catch (NumberFormatException e) {
                Toast.makeText(requireContext(), "Input tidak valid", Toast.LENGTH_SHORT).show();
            }
        });

        btnReset.setOnClickListener(v -> {
            etTotal.setText("");
            etBulan.setText("");
            tvHasil.setText("Hasil: -");
            etTotal.requestFocus();
        });

        return view;
    }
}
