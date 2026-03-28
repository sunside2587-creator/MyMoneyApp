package com.example.mymoney;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "table_transaksi")
public class Transaksi {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String keterangan;
    public long nominal;
    public String jenis;
    public String tanggal;

    public Transaksi(String keterangan, long nominal, String jenis, String tanggal) {
        this.keterangan = keterangan;
        this.nominal = nominal;
        this.jenis = jenis;
        this.tanggal = tanggal;
    }
}