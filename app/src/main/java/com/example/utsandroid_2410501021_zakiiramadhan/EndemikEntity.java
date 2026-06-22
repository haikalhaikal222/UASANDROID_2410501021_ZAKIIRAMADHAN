package com.example.utsandroid_2410501021_zakiiramadhan;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;

@Entity(tableName = "tabel_endemik")
public class EndemikEntity {
    @PrimaryKey
    @NonNull
    @SerializedName("id")
    public String id = "";

    @SerializedName("nama")
    public String nama;

    @SerializedName("tipe")
    public String kategori;

    @SerializedName("foto")
    public String gambar;

    @SerializedName("deskripsi")
    public String deskripsi;

    // FITUR BARU: Penanda Favorit (Tidak ada di JSON, khusus lokal)
    public boolean isFavorite = false;
}
