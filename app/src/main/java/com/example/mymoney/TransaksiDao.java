package com.example.mymoney;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface TransaksiDao {

    @Insert
    void insert(Transaksi transaksi);

    @Query("SELECT * FROM table_transaksi ORDER BY id DESC")
    LiveData<List<Transaksi>> getAllTransaksi();

    @Query("SELECT SUM(nominal) FROM table_transaksi WHERE jenis = 'Pemasukan'")
    LiveData<Long> getTotalPemasukan();

    @Query("SELECT SUM(nominal) FROM table_transaksi WHERE jenis = 'Pengeluaran'")
    LiveData<Long> getTotalPengeluaran();
}