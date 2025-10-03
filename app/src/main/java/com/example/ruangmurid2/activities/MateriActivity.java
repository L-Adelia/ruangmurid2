package com.example.ruangmurid2.activities;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ruangmurid2.R;
import com.example.ruangmurid2.adapters.MateriAdapter;
import com.example.ruangmurid2.database.DBHelper;
import com.example.ruangmurid2.models.Materi;

import java.util.ArrayList;

public class MateriActivity extends AppCompatActivity {
    DBHelper dbHelper;
    RecyclerView rvMateri;
    ArrayList<Materi> materiList;
    MateriAdapter adapter;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_materi);

        dbHelper = new DBHelper(this);
        rvMateri = findViewById(R.id.rvMateri);
        btnAdd = findViewById(R.id.btnAdd);

        materiList = new ArrayList<>();
        adapter = new MateriAdapter(this, materiList, new MateriAdapter.OnMateriListener() {
            @Override
            public void onEdit(Materi materi) {
                showFormDialog(materi);
            }

            @Override
            public void onDelete(Materi materi) {
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                db.delete(DBHelper.TABLE_MATERI, "id=?", new String[]{String.valueOf(materi.getId())});
                loadMateri();
            }
        });

        rvMateri.setLayoutManager(new LinearLayoutManager(this));
        rvMateri.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> showFormDialog(null));

        loadMateri();
    }

    private void loadMateri() {
        materiList.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DBHelper.TABLE_MATERI, null);
        if (cursor.moveToFirst()) {
            do {
                materiList.add(new Materi(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        adapter.notifyDataSetChanged();
    }

    private void showFormDialog(Materi materi) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(materi == null ? "Tambah Materi" : "Edit Materi");

        // Inflate custom form
        final android.view.View view = getLayoutInflater().inflate(R.layout.dialog_materi, null);
        builder.setView(view);

        EditText etJudul = view.findViewById(R.id.etJudul);
        EditText etDeskripsi = view.findViewById(R.id.etDeskripsi);
        EditText etGuru = view.findViewById(R.id.etGuru);
        EditText etLink = view.findViewById(R.id.etLink);

        if (materi != null) {
            etJudul.setText(materi.getJudul());
            etDeskripsi.setText(materi.getDeskripsi());
            etGuru.setText(materi.getGuru());
            etLink.setText(materi.getLink());
        }

        builder.setPositiveButton("Simpan", (dialog, which) -> {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DBHelper.COL_JUDUL, etJudul.getText().toString());
            values.put(DBHelper.COL_DESKRIPSI, etDeskripsi.getText().toString());
            values.put(DBHelper.COL_GURU, etGuru.getText().toString());
            values.put(DBHelper.COL_LINK, etLink.getText().toString());

            if (materi == null) {
                db.insert(DBHelper.TABLE_MATERI, null, values);
            } else {
                db.update(DBHelper.TABLE_MATERI, values, "id=?", new String[]{String.valueOf(materi.getId())});
            }
            loadMateri();
        });
        builder.setNegativeButton("Batal", null);
        builder.show();
    }
}
