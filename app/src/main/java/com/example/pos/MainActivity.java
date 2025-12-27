package com.example.pos;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        EditText editSearch = findViewById(R.id.editSearch); // ID dari activity_main.xml

        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            tab.setText(position == 0 ? "HONDA" : "YAMAHA");
        }).attach();

        // LOGIKA PENCARIAN
        editSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Mencari fragment yang sedang aktif berdasarkan posisi ViewPager
                // Tag "f" + posisi adalah standar ViewPager2
                MotorFragment fragment = (MotorFragment) getSupportFragmentManager()
                        .findFragmentByTag("f" + viewPager.getCurrentItem());

                if (fragment != null) {
                    fragment.filterData(s.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    class ViewPagerAdapter extends FragmentStateAdapter {
        public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            return new MotorFragment(position == 0 ? "HONDA" : "YAMAHA");
        }

        @Override
        public int getItemCount() {
            return 2;
        }
    }

    public static class MotorFragment extends Fragment {
        private String merk;
        private List<Motor> listAsli = new ArrayList<>(); // Menyimpan data asli
        private MotorAdapter adapter;

        public MotorFragment(String merk) {
            this.merk = merk;
        }

        @Nullable
        @Override
        public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
            View view = inflater.inflate(R.layout.fragment_motor, container, false);
            RecyclerView rv = view.findViewById(R.id.rvMotorFragment);
            rv.setLayoutManager(new LinearLayoutManager(getContext()));

            listAsli.clear();
            if (merk.equals("HONDA")) {
                listAsli.add(new Motor("HONDA SUPER CUB C125", "Rp 79.941.000", R.drawable.honda_super_cub, "READY STOCK", "Tipe Mesin\t4-stroke SOHC 2-Valve\n" +
                        "Kapasitas Mesin\t124 cc\n" +
                        "Sistem Suplai Bahan Bakar\tPGM-FI\n" +
                        "Diameter X Langkah\t50 x 63,1 mm\n" +
                        "Tipe Transmisi\tManual, 4-speed\n" +
                        "Rasio Kompresi\t10 : 1\n" +
                        "Daya Maksimum\t7,2 kW / 7.500 rpm\n" +
                        "Torsi Maksimum\t10,4 nM / 6.250 rpm\n" +
                        "Tipe Starter\tElectric\n" +
                        "Tipe Kopling\tWet, Multiple With Coil Spring\n" +
                        "Sistem Pendingin Mesin\tAir-cooled\n", "124 cc", "Manual", "3,7 L"));
                listAsli.add(new Motor("Supra X 125 FI", "Rp 21.350.000", R.drawable.supra_x, "READY STOCK", "Tipe Mesin\t4-Langkah, SOHC, Silinder Tunggal\n" +
                        "Kapasitas Mesin\t124,89 cc\n" +
                        "Sistem Suplai Bahan Bakar\tPGM-FI (Programmed Fuel Injection)\n" +
                        "Diameter X Langkah\t52,4 x 57,9 mm\n" +
                        "Tipe Tranmisi\t4 Speed, Rotary\n" +
                        "Rasio Kompresi\t9,3:1\n" +
                        "Daya Maksimum\t7,40 kW (10,1 PS) / 8.000 rpm\n" +
                        "Torsi Maksimum\t9,30 Nm (0,95 kgf.m) / 4.000 rpm\n" +
                        "Tipe Starter\tStarter Kaki dan Elektrik\n" +
                        "Tipe Kopling\tMultiplate Wet Clutch with Coil Spring\n" +
                        "Sistem Pendingin Mesin\tPendingin Udara\n" +
                        "Pola Perpindahan Gigi\tN-1-2-3-4-N\n" +
                        "Tipe Rangka\tTulang punggung\n" +
                        "Tipe Suspensi Depan\tTeleskopik\n" +
                        "Tipe Suspensi Belakang\tLengan Ayun dengan Suspensi Ganda\n" +
                        "Ukuran Ban Depan\t70/90 - 17 M/C 38P\n" +
                        "Ukuran Ban Belakang\t80/90 - 17 M/C 44P\n" +
                        "Rem Depan\tCakram Hidrolik dengan Piston Tunggal\n" +
                        "Rem Belakang\tCakram Hidrolik dengan Piston Tunggal (CW)Tromol (SW)\n" +
                        " \n" +
                        "\n" +
                        "Panjang X Lebar X Tinggi\t1.918 x 709 x 1.101 mm\n" +
                        "Jarak Sumbu Roda\t1.235 mm\n" +
                        "Jarak Terendah Ke Tanah\t136,5 mm\n" +
                        "Curb Weight\t106 kg (CW)103 kg (SW)\n" +
                        "Kapasitas Tangki Bahan Bakar\t4 Liter\n" +
                        "Kapasitas Minyak Pelumas\t0,7 Liter pada penggantian periodik\n" +
                        "Tipe Baterai Atau Aki\t12V - 3.0 Ah\n" +
                        "Sistem Pengapian\tFull Transisterized\n" +
                        "Tipe Busi\tNGK CPR6EA-9 / ND U20EPR9\n", "124,89 cc", "4 Speed", "4 Liter"));
                listAsli.add(new Motor("Supra GTR 150", "Rp 26.715.000", R.drawable.supra_gtr, "READY STOCK", "Konsep Grand Touring...", "149,16 cc", "Manual", "4,5 Liter"));
                listAsli.add(new Motor("CRF250L", "Rp 86.717.000", R.drawable.crf250l, "INDENT", "Motor dual-purpose...", "249,67 cc", "Manual", "7,8 Liter"));
                listAsli.add(new Motor("CBR250RR", "Rp 66.989.000", R.drawable.cbr250rr, "READY STOCK", "Sport 250cc...", "249.7 cc", "Manual", "14,5 Liter"));
                listAsli.add(new Motor("CBR150R", "Rp 39.020.000", R.drawable.cbr150r, "READY STOCK", "DNA balap...", "149,16 cc", "Manual", "12 Liter"));
                listAsli.add(new Motor("Honda CB150X", "Rp 35.020.000", R.drawable.cb150x, "READY STOCK", "Adventure turing...", "149,16 cc", "Manual", "12 Liter"));
                listAsli.add(new Motor("Genio", "Rp 20.075.000", R.drawable.genio, "READY STOCK", "Fashionable...", "109,55 cc", "Otomatis", "4,2 L"));
                listAsli.add(new Motor("Scoopy", "Rp 22.876.000", R.drawable.scoopy, "READY STOCK", "Retro modern...", "109,5 cc", "Otomatis", "4,2 L"));
                listAsli.add(new Motor("Vario 125 Street", "Rp 26.499.000", R.drawable.vario125, "READY STOCK", "Sporty matic...", "124,8 cm³", "Otomatis", "5,5 Liter"));
            } else {
                listAsli.add(new Motor("YAMAHA FINO 125", "Rp 20.400.000", R.drawable.fino, "READY STOCK", "Klasik Blue Core...", "125 cc", "Automatic", "4,2 L"));
                listAsli.add(new Motor("FREEGO 125", "Rp 22.315.000", R.drawable.freego, "READY STOCK", "Amazing Matic...", "125 cc", "Automatic", "4,2 L"));
                listAsli.add(new Motor("X-Ride 125", "Rp 20.875.000", R.drawable.xride, "READY STOCK", "Adventure...", "125 cc", "Automatic", "4,2 L"));
                listAsli.add(new Motor("GEAR 125", "Rp 19.045.000", R.drawable.gear125, "READY STOCK", "Multiguna...", "124.96 cc", "Otomatis", "4,2 L"));
                listAsli.add(new Motor("MIO M3 125", "Rp 18.305.000", R.drawable.mio_m3, "READY STOCK", "Ekonomis...", "124,96 cc", "Automatic", "4,2 L"));
                listAsli.add(new Motor("NMAX 155", "Rp 36.300.000", R.drawable.nmax155, "READY STOCK", "Maxi Scooter...", "155.09 cc", "Automatic", "7,1 L"));
                listAsli.add(new Motor("AEROX ALPHA", "Rp 29.900.000", R.drawable.aerox, "READY STOCK", "Super Sport...", "155,09cc", "Otomatis", "5,5 L"));
                listAsli.add(new Motor("NMAX TURBO / NEO", "Rp 33.415.000", R.drawable.nmax_turbo, "READY STOCK", "YECVT Turbo...", "155cc", "Automatic", "7,1 L"));
                listAsli.add(new Motor("NMAX 250", "Rp 67.965.000", R.drawable.nmax250, "READY STOCK", "Maxi premium...", "249.8 cc", "Automatic", "13 L"));
                listAsli.add(new Motor("LEXI LX 155", "Rp 26.800.000", R.drawable.lexi, "READY STOCK", "Dek rata...", "155,09 cc", "Automatic", "4,2 L"));
            }

            // Inisialisasi adapter dengan data awal (semua data)
            adapter = new MotorAdapter(new ArrayList<>(listAsli), getContext());
            rv.setAdapter(adapter);
            return view;
        }

        // FUNGSI UNTUK MENYARING DATA SAAT MENGETIK
        public void filterData(String query) {
            List<Motor> filteredList = new ArrayList<>();
            for (Motor motor : listAsli) {
                if (motor.nama.toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(motor);
                }
            }
            if (adapter != null) {
                adapter.updateList(filteredList);
            }
        }
    }
}