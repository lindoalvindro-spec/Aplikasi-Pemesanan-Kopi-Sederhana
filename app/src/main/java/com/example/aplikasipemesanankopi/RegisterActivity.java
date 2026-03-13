package com.example.aplikasipemesanankopi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        EditText etKonfirmasiPassword = findViewById(R.id.etKonfirmasiPassword);
        EditText etNamaLengkap = findViewById(R.id.etnamalengkap);
        EditText etEmail = findViewById(R.id.etemail1);
        ;



        Button btnRegister = findViewById(R.id.btnLogin);

        btnRegister.setOnClickListener(v -> {
            String username = etUsername.getText().toString();
            String password = etPassword.getText().toString();
            String konfirmasiPassword = etKonfirmasiPassword.getText().toString();
            String namaLengkap = etNamaLengkap.getText().toString();
            String email = etEmail.getText().toString();


            if (!username.isEmpty() && !password.isEmpty() && !konfirmasiPassword.isEmpty() && !namaLengkap.isEmpty() && !email.isEmpty()) {
                Toast.makeText(this, "Registrasi Berhasil! Silakan Login", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}