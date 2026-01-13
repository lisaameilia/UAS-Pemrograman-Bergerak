
package com.example.modul6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class FinanceHomeFragment extends Fragment {

    public FinanceHomeFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_finance_home, container, false);

        MaterialCardView cardDiskon = view.findViewById(R.id.cardDiskon);
        MaterialCardView cardPajak = view.findViewById(R.id.cardPajak);
        MaterialCardView cardCicilan = view.findViewById(R.id.cardCicilan);

        cardDiskon.setOnClickListener(v -> open(new FinanceDiscountFragment()));
        cardPajak.setOnClickListener(v -> open(new FinanceTaxFragment()));
        cardCicilan.setOnClickListener(v -> open(new FinanceInstallmentFragment()));

        return view;
    }

    private void open(Fragment fragment) {
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.finance_fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
