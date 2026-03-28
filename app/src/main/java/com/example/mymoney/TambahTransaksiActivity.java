package com.example.mymoney;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class TambahTransaksiActivity extends AppCompatActivity {

    private Calendar calendar = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_transaksi);

        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);

        // Inisialisasi Toolbar dan tombol kembali
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        
        // Klik pada icon navigation (tombol back di toolbar)
        toolbar.setNavigationOnClickListener(v -> finish());

        EditText etNominal = findViewById(R.id.etNominal);
        EditText etKeterangan = findViewById(R.id.etKeterangan);
        EditText etTanggal = findViewById(R.id.etTanggal);
        RadioGroup rgJenis = findViewById(R.id.rgJenis);
        Button btnSimpan = findViewById(R.id.btnSimpan);

        updateLabel(etTanggal);

        etTanggal.setOnClickListener(v -> {
            new DatePickerDialog(this, (view, year, month, day) -> {
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, month);
                calendar.set(Calendar.DAY_OF_MONTH, day);
                updateLabel(etTanggal);
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnSimpan.setOnClickListener(v -> {
            String nominalStr = etNominal.getText().toString();
            String keterangan = etKeterangan.getText().toString();
            String tanggal = etTanggal.getText().toString();

            int selectedId = rgJenis.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Pilih jenis transaksi!", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rbSelected = findViewById(selectedId);
            String jenis = rbSelected.getText().toString();

            if (nominalStr.isEmpty() || keterangan.isEmpty() || tanggal.isEmpty()) {
                Toast.makeText(this, "Harap isi semua kolom!", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    long nominal = Long.parseLong(nominalStr);
                    Transaksi baru = new Transaksi(keterangan, nominal, jenis, tanggal);

                    AppDatabase db = AppDatabase.getDatabase(getApplicationContext());
                    AppDatabase.databaseWriteExecutor.execute(() -> {
                        db.transaksiDao().insert(baru);
                        runOnUiThread(() -> {
                            Toast.makeText(this, "Data Berhasil Disimpan", Toast.LENGTH_SHORT).show();
                            finish();
                        });
                    });
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Nominal harus angka!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void updateLabel(EditText editText) {
        String format = "dd-MM-yyyy";
        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.US);
        editText.setText(sdf.format(calendar.getTime()));
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}