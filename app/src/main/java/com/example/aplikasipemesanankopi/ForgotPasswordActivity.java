package com.example.aplikasipemesanankopi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etNewPassword = findViewById(R.id.etNewPassword);
        Button btnReset = findViewById(R.id.btnReset);
        TextView tvBackToLogin = findViewById(R.id.tvBackToLogin);

        btnReset.setOnClickListener(v -> {
            String email = etEmail.getText().toString();
            String password = etNewPassword.getText().toString();

            if (!email.isEmpty() && !password.isEmpty()) {
                Toast.makeText(this, "Password Berhasil Diubah!", Toast.LENGTH_SHORT).show();
                // Kembali ke Login
                finish();
            } else {
                Toast.makeText(this, "Harap isi semua field!", Toast.LENGTH_SHORT).show();
            }
        });

        tvBackToLogin.setOnClickListener(v -> finish());
    }
}