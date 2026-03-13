package com.example.aplikasipemesanankopi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class HalamanActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_halaman);

        LinearLayout btnMenuNav = findViewById(R.id.btnMenuNav);
        LinearLayout btnLogOut = findViewById(R.id.btnLogOut);

        // Berpindah ke MenuActivity saat tombol Menu ditekan
        if (btnMenuNav != null) {
            btnMenuNav.setOnClickListener(v -> {
                Intent intent = new Intent(HalamanActivity.this, MenuActivity.class);
                startActivity(intent);
            });
        }

        // Fungsi Log Out
        if (btnLogOut != null) {
            btnLogOut.setOnClickListener(v -> {
                Toast.makeText(HalamanActivity.this, "Berhasil Log Out", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(HalamanActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }
    }
}
