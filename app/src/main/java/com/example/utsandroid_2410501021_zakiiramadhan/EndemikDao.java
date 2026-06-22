package com.example.utsandroid_2410501021_zakiiramadhan;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface EndemikDao {
    // Ubah ke IGNORE agar tidak menimpa data yang sudah di-favorit-kan
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertAll(List<EndemikEntity> endemikList);

    @Query("SELECT * FROM tabel_endemik WHERE kategori = 'Hewan'")
    List<EndemikEntity> getHewan();

    @Query("SELECT * FROM tabel_endemik WHERE kategori = 'Tumbuhan'")
    List<EndemikEntity> getTumbuhan();

    // FITUR BARU: Update status favorit dan ambil data favorit
    @Query("UPDATE tabel_endemik SET isFavorite = :status WHERE id = :id")
    void updateFavorite(String id, boolean status);

    @Query("SELECT * FROM tabel_endemik WHERE isFavorite = 1")
    List<EndemikEntity> getSemuaFavorit();
}