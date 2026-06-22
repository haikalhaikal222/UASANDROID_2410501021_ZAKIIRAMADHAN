package com.example.utsandroid_2410501021_zakiiramadhan;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    // Ganti string di bawah dengan endpoint JSON asli kamu
    @GET("data_endemik/endemik.json")
    Call<List<EndemikEntity>> getEndemikData();
}
