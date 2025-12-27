package com.example.pos;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MotorAdapter extends RecyclerView.Adapter<MotorAdapter.ViewHolder> {

    private List<Motor> motorList;
    private Context context;

    public MotorAdapter(List<Motor> motorList, Context context) {
        this.motorList = motorList;
        this.context = context;
    }

    // --- FITUR TAMBAHAN UNTUK SEARCH BAR ---
    // Fungsi ini dipanggil dari MainActivity saat user mengetik di kolom pencarian
    public void updateList(List<Motor> newList) {
        this.motorList = newList;
        notifyDataSetChanged(); // Memberitahu adapter bahwa data telah berubah
    }
    // ---------------------------------------

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_motor, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Motor motor = motorList.get(position);

        holder.txtNama.setText(motor.nama);
        holder.txtHarga.setText(motor.harga);
        holder.imgMotor.setImageResource(motor.gambar);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);

            // Mengirim SEMUA data ke DetailActivity
            intent.putExtra("nama", motor.nama);
            intent.putExtra("harga", motor.harga);
            intent.putExtra("gambar", motor.gambar);
            intent.putExtra("status", motor.status);
            intent.putExtra("deskripsi", motor.deskripsi);
            intent.putExtra("mesin", motor.mesin);
            intent.putExtra("transmisi", motor.transmisi);
            intent.putExtra("tangki", motor.tangki);

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return motorList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNama, txtHarga;
        ImageView imgMotor;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNama = itemView.findViewById(R.id.txtNama);
            txtHarga = itemView.findViewById(R.id.txtHarga);
            imgMotor = itemView.findViewById(R.id.imgMotor);
        }
    }
}