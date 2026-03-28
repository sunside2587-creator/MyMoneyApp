package com.example.mymoney;

import android.content.Intent; // Tambahan import
import android.os.Bundle;
import android.widget.Button;   // Tambahan import
import android.widget.EditText; // Tambahan import
import android.widget.Toast;    // Tambahan import

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 1. Hubungkan variabel Java dengan ID di XML
        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        // 2. Logika ketika tombol ditekan
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString();
            String password = etPassword.getText().toString();

            // Poin 2: Validasi Login
            if (username.equals("admin") && password.equals("1234")) {
                // Jika benar: Pindah ke MainActivity (Beranda)
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // Menutup Login agar tidak bisa balik lagi pakai tombol back
            } else {
                // Jika salah: Muncul peringatan Toast (Sesuai Poin 2 Tugas)
                Toast.makeText(this, "Username atau Password salah", Toast.LENGTH_SHORT).show();
            }
        });
    } // Penutup onCreate
} // Penutup Class