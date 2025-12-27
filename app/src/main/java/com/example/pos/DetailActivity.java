package com.example.pos;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 1. Inisialisasi View berdasarkan ID di Layout CoordinatorLayout kamu
        ImageView img = findViewById(R.id.imgDetail);
        TextView txtNama = findViewById(R.id.txtNamaDetail);
        TextView txtHarga = findViewById(R.id.txtHargaDetail);
        TextView txtStatus = findViewById(R.id.txtStatusDetail);
        TextView txtMesin = findViewById(R.id.txtMesinDetail);
        TextView txtTangki = findViewById(R.id.txtTangkiDetail);
        TextView txtDesc = findViewById(R.id.txtDescDetail);
        TextView txtCicilan = findViewById(R.id.txtCicilan);
        MaterialButton btnWA = findViewById(R.id.btnOrderWA);

        // 2. Ambil data dari Intent (dikirim dari Adapter)
        Bundle b = getIntent().getExtras();
        if (b != null) {
            String nama = b.getString("nama");
            String hargaStr = b.getString("harga");
            String status = b.getString("status");
            String mesin = b.getString("mesin");
            String tangki = b.getString("tangki");
            String deskripsi = b.getString("deskripsi");
            int gbr = b.getInt("gambar");

            // 3. Set data ke komponen UI
            txtNama.setText(nama);
            txtHarga.setText(hargaStr);
            txtStatus.setText(status);
            txtDesc.setText(deskripsi);
            txtMesin.setText("Mesin:\n" + mesin);
            txtTangki.setText("Tangki:\n" + tangki);
            img.setImageResource(gbr);

            // 4. LOGIKA HITUNG CICILAN OTOMATIS
            try {
                // Menghilangkan "Rp" dan titik agar bisa dihitung
                String cleanHarga = hargaStr.replaceAll("[^0-9]", "");
                long hargaAngka = Long.parseLong(cleanHarga);

                // Rumus: DP 20%, Bunga 1.5% flat, Tenor 35 Bulan
                long dp = (long) (hargaAngka * 0.2);
                long pokokHutang = hargaAngka - dp;
                long bunga = (long) (pokokHutang * 0.015 * 35);
                long totalBayar = pokokHutang + bunga;
                long cicilanPerBulan = totalBayar / 35;

                txtCicilan.setText("Rp " + String.format("%,d", cicilanPerBulan) + " x 35 Bulan");
            } catch (Exception e) {
                txtCicilan.setText("Hubungi Sales untuk Kredit");
            }

            // 5. Tombol WhatsApp (Pesan Otomatis)
            btnWA.setOnClickListener(v -> {
                String pesan = "Halo Sales, saya tertarik dengan unit " + nama + " (" + hargaStr + "). Bisa bantu kirim rincian cicilannya?";
                String url = "https://api.whatsapp.com/send?phone=6285701900103" + Uri.encode(pesan);
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            });
        }
    }
}