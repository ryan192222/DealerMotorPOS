package com.example.pos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MotorFragment extends Fragment {
    private String merk;

    public MotorFragment(String merk) {
        this.merk = merk;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_motor, container, false);
        RecyclerView rv = view.findViewById(R.id.rvMotorFragment);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Motor> list = new ArrayList<>();

        if (merk.equals("HONDA")) {
            list.add(new Motor("HONDA SUPER CUB C125", "Rp 79.941.000", R.drawable.honda_super_cub, "READY", "Retro Premium...", "124 cc", "Manual", "3,7 L"));
            list.add(new Motor("Supra X 125 FI", "Rp 21.350.000", R.drawable.supra_x, "READY", "Legenda irit...", "125 cc", "Manual", "4 L"));
            // ... masukkan semua motor honda di sini
        } else {
            list.add(new Motor("NMAX 155", "Rp 36.300.000", R.drawable.nmax155, "READY", "Maxi Yamaha...", "155 cc", "Matic", "7,1 L"));
            list.add(new Motor("AEROX ALPHA", "Rp 29.900.000", R.drawable.aerox, "READY", "Sporty matic...", "155 cc", "Matic", "5,5 L"));
            // ... masukkan semua motor yamaha di sini
        }

        MotorAdapter adapter = new MotorAdapter(list, getContext());
        rv.setAdapter(adapter);
        return view;
    }
}