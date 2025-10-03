package com.example.ruangmurid2.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ruangmurid2.R;
import com.example.ruangmurid2.models.Jadwal;

import java.util.ArrayList;

public class JadwalAdapter extends RecyclerView.Adapter<JadwalAdapter.ViewHolder> {
    private Context context;
    private ArrayList<Jadwal> list;
    private OnJadwalListener listener;

    public interface OnJadwalListener {
        void onEdit(Jadwal jadwal);
        void onDelete(Jadwal jadwal);
    }

    public JadwalAdapter(Context context, ArrayList<Jadwal> list, OnJadwalListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_jadwal, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Jadwal j = list.get(position);
        holder.tvHari.setText(j.getHari());
        holder.tvJam.setText(j.getJam());
        holder.tvMateri.setText(j.getMateri());

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(j));
        holder.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Hapus Jadwal")
                    .setMessage("Yakin ingin menghapus?")
                    .setPositiveButton("Ya", (d, w) -> listener.onDelete(j))
                    .setNegativeButton("Tidak", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvHari, tvJam, tvMateri;
        ImageButton btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHari = itemView.findViewById(R.id.tvHari);
            tvJam = itemView.findViewById(R.id.tvJam);
            tvMateri = itemView.findViewById(R.id.tvMateri);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
