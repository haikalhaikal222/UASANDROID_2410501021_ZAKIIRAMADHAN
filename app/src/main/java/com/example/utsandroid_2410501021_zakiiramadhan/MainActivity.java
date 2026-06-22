package com.example.utsandroid_2410501021_zakiiramadhan;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnMasuk).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, HomeActivity.class));
            finish();
        });
    }
}