package com.example.utsandroid_2410501021_zakiiramadhan;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EndemikAdapter extends RecyclerView.Adapter<EndemikAdapter.ViewHolder> {
    private List<EndemikEntity> listData = new ArrayList<>();
    private Context context;

    public void setData(List<EndemikEntity> data, Context ctx) {
        this.listData = data;
        this.context = ctx;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_endemik_modern, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EndemikEntity item = listData.get(position);
        holder.tvNama.setText(item.nama);
        holder.tvKategori.setText(item.kategori);

        Glide.with(holder.itemView.getContext()).load(item.gambar).into(holder.imgEndemik);

        // Atur gambar ikon favorit sesuai status
        if (item.isFavorite) {
            holder.imgFav.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            holder.imgFav.setImageResource(android.R.drawable.btn_star_big_off);
        }

        // FITUR 1: Gambar ditekan memunculkan Detail Deskripsi
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("NAMA", item.nama);
            intent.putExtra("KATEGORI", item.kategori);
            intent.putExtra("GAMBAR", item.gambar);
            intent.putExtra("DESKRIPSI", item.deskripsi);
            context.startActivity(intent);
        });

        // FITUR 2: Tombol Favorit ditekan
        holder.imgFav.setOnClickListener(v -> {
            item.isFavorite = !item.isFavorite; // Balikkan status (True jadi False, dsb)
            notifyItemChanged(position); // Update UI ikon langsung

            // Simpan status baru ke Database secara Background
            ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.execute(() -> {
                AppDatabase.getDatabase(context).endemikDao().updateFavorite(item.id, item.isFavorite);
            });
        });
    }

    @Override
    public int getItemCount() {
        return listData.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvKategori;
        ImageView imgEndemik, imgFav;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNama);
            tvKategori = itemView.findViewById(R.id.tvKategori);
            imgEndemik = itemView.findViewById(R.id.imgEndemik);
            imgFav = itemView.findViewById(R.id.imgFav);
        }
    }
}