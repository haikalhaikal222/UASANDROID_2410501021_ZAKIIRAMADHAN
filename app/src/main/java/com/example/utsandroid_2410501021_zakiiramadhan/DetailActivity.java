package com.example.utsandroid_2410501021_zakiiramadhan;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView img = findViewById(R.id.detailImg);
        TextView tvNama = findViewById(R.id.detailNama);
        TextView tvKategori = findViewById(R.id.detailKategori);
        TextView tvDeskripsi = findViewById(R.id.detailDeskripsi);

        // Mengambil data yang dilempar dari Adapter
        String nama = getIntent().getStringExtra("NAMA");
        String kategori = getIntent().getStringExtra("KATEGORI");
        String gambar = getIntent().getStringExtra("GAMBAR");
        String deskripsi = getIntent().getStringExtra("DESKRIPSI");

        tvNama.setText(nama);
        tvKategori.setText(kategori);
        tvDeskripsi.setText(deskripsi);

        Glide.with(this).load(gambar).into(img);
    }
}