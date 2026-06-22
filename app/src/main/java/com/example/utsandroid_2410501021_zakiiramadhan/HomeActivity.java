package com.example.utsandroid_2410501021_zakiiramadhan;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        fetchDataFromApi();

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();
            if (id == R.id.nav_hewan) selectedFragment = new HewanFragment();
            else if (id == R.id.nav_tumbuhan) selectedFragment = new TumbuhanFragment();

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment).commit();
            }
            return true;
        });

        // Tampilan awal langsung buka Fragment Hewan
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HewanFragment()).commit();
        }
    }

    private void fetchDataFromApi() {
        RetrofitClient.getService().getEndemikData().enqueue(new Callback<List<EndemikEntity>>() {
            @Override
            public void onResponse(Call<List<EndemikEntity>> call, Response<List<EndemikEntity>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ExecutorService executor = Executors.newSingleThreadExecutor();
                    executor.execute(() -> {
                        // Menyimpan ke Room Database di Background
                        AppDatabase.getDatabase(HomeActivity.this).endemikDao().insertAll(response.body());
                    });
                }
            }

            @Override
            public void onFailure(Call<List<EndemikEntity>> call, Throwable t) {
                Toast.makeText(HomeActivity.this, "Gagal ambil API: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
