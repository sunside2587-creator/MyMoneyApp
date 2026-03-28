package com.example.mymoney;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TransaksiAdapter extends RecyclerView.Adapter<TransaksiAdapter.TransaksiViewHolder> {

    private List<Transaksi> listTransaksi = new ArrayList<>();

    public void setList(List<Transaksi> list) {
        this.listTransaksi = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TransaksiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaksi, parent, false);
        return new TransaksiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransaksiViewHolder holder, int position) {
        Transaksi current = listTransaksi.get(position);

        holder.tvKeterangan.setText(current.keterangan);
        holder.tvTanggal.setText(current.tanggal);

        // Update indikator warna dan teks nominal
        if ("Pemasukan".equals(current.jenis)) {
            holder.tvNominal.setText("+ Rp " + formatRupiah(current.nominal));
            holder.tvNominal.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.pemasukan));
            holder.vIndicator.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.pemasukan));
        } else {
            holder.tvNominal.setText("- Rp " + formatRupiah(current.nominal));
            holder.tvNominal.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.pengeluaran));
            holder.vIndicator.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.pengeluaran));
        }
    }

    private String formatRupiah(long nominal) {
        return String.format("%,d", nominal).replace(',', '.');
    }

    @Override
    public int getItemCount() {
        return listTransaksi.size();
    }

    public static class TransaksiViewHolder extends RecyclerView.ViewHolder {
        TextView tvKeterangan, tvTanggal, tvNominal;
        View vIndicator;

        public TransaksiViewHolder(@NonNull View itemView) {
            super(itemView);
            tvKeterangan = itemView.findViewById(R.id.tvItemKeterangan);
            tvTanggal = itemView.findViewById(R.id.tvItemTanggal);
            tvNominal = itemView.findViewById(R.id.tvItemNominal);
            vIndicator = itemView.findViewById(R.id.vIndicator);
        }
    }
}