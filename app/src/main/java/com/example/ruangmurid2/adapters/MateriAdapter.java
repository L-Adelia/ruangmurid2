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
import com.example.ruangmurid2.models.Materi;

import java.util.ArrayList;

public class MateriAdapter extends RecyclerView.Adapter<MateriAdapter.ViewHolder> {
    private Context context;
    private ArrayList<Materi> list;
    private OnMateriListener listener;

    public interface OnMateriListener {
        void onEdit(Materi materi);
        void onDelete(Materi materi);
    }

    public MateriAdapter(Context context, ArrayList<Materi> list, OnMateriListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_materi, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Materi materi = list.get(position);
        holder.tvJudul.setText(materi.getJudul());
        holder.tvGuru.setText("Guru: " + materi.getGuru());
        holder.tvDeskripsi.setText(materi.getDeskripsi());
        holder.tvLink.setText(materi.getLink());

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(materi));
        holder.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Hapus Materi")
                    .setMessage("Yakin ingin menghapus?")
                    .setPositiveButton("Ya", (d, w) -> listener.onDelete(materi))
                    .setNegativeButton("Tidak", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvDeskripsi, tvGuru, tvLink;
        ImageButton btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tvJudul);
            tvDeskripsi = itemView.findViewById(R.id.tvDeskripsi);
            tvGuru = itemView.findViewById(R.id.tvGuru);
            tvLink = itemView.findViewById(R.id.tvLink);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
