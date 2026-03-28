package com.example.mymoney;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvSaldo, tvMasuk, tvKeluar, tvEmpty;
    private RecyclerView rvTransaksi;
    private TransaksiAdapter adapter;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Inisialisasi View
        tvSaldo = findViewById(R.id.tvTotalSaldo);
        tvMasuk = findViewById(R.id.tvTotalPemasukan);
        tvKeluar = findViewById(R.id.tvTotalPengeluaran);
        tvEmpty = findViewById(R.id.tvEmpty);
        rvTransaksi = findViewById(R.id.rvTransaksi);
        FloatingActionButton fabTambah = findViewById(R.id.fabTambah);

        // 2. Setup RecyclerView (Poin 3)
        adapter = new TransaksiAdapter();
        rvTransaksi.setLayoutManager(new LinearLayoutManager(this));
        rvTransaksi.setAdapter(adapter);

        // 3. Setup Database
        db = AppDatabase.getDatabase(this);

        // 4. Pindah ke Halaman Tambah (Skenario 4)
        fabTambah.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TambahTransaksiActivity.class);
            startActivity(intent);
        });

        // 5. MONITORING DATA (Poin 6: Auto-Update)
        updateDashboard();
    }

    private void updateDashboard() {
        // Mengamati Daftar Transaksi
        db.transaksiDao().getAllTransaksi().observe(this, list -> {
            if (list.size() > 0) {
                tvEmpty.setVisibility(View.GONE);
                rvTransaksi.setVisibility(View.VISIBLE);
                adapter.setList(list);
            } else {
                tvEmpty.setVisibility(View.VISIBLE);
                rvTransaksi.setVisibility(View.GONE);
            }
        });

        // Mengamati Total Pemasukan
        db.transaksiDao().getTotalPemasukan().observe(this, masuk -> {
            long totalMasuk = (masuk != null) ? masuk : 0;
            tvMasuk.setText("Rp " + totalMasuk);
            hitungSaldo();
        });

        // Mengamati Total Pengeluaran
        db.transaksiDao().getTotalPengeluaran().observe(this, keluar -> {
            long totalKeluar = (keluar != null) ? keluar : 0;
            tvKeluar.setText("Rp " + totalKeluar);
            hitungSaldo();
        });
    }

    private void hitungSaldo() {
        // Logika Saldo: Pemasukan - Pengeluaran (Poin Instruksi Logika)
        db.transaksiDao().getTotalPemasukan().observe(this, masuk -> {
            db.transaksiDao().getTotalPengeluaran().observe(this, keluar -> {
                long m = (masuk != null) ? masuk : 0;
                long k = (keluar != null) ? keluar : 0;
                long total = m - k;
                tvSaldo.setText("Rp " + total);
            });
        });
    }
}