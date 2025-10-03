package com.example.ruangmurid2.activities;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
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
import com.example.ruangmurid2.adapters.JadwalAdapter;
import com.example.ruangmurid2.database.DBHelper;
import com.example.ruangmurid2.models.Jadwal;
import com.example.ruangmurid2.utils.ReminderReceiver;

import java.util.ArrayList;
import java.util.Calendar;

public class JadwalActivity extends AppCompatActivity {
    DBHelper dbHelper;
    RecyclerView rvJadwal;
    ArrayList<Jadwal> jadwalList;
    JadwalAdapter adapter;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jadwal);

        dbHelper = new DBHelper(this);
        rvJadwal = findViewById(R.id.rvJadwal);
        btnAdd = findViewById(R.id.btnAdd);

        jadwalList = new ArrayList<>();
        adapter = new JadwalAdapter(this, jadwalList, new JadwalAdapter.OnJadwalListener() {
            @Override
            public void onEdit(Jadwal jadwal) {
                showFormDialog(jadwal);
            }

            @Override
            public void onDelete(Jadwal jadwal) {
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                db.delete(DBHelper.TABLE_JADWAL, "id=?", new String[]{String.valueOf(jadwal.getId())});
                loadJadwal();
            }
        });

        rvJadwal.setLayoutManager(new LinearLayoutManager(this));
        rvJadwal.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> showFormDialog(null));

        loadJadwal();
    }

    private void loadJadwal() {
        jadwalList.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DBHelper.TABLE_JADWAL, null);
        if (cursor.moveToFirst()) {
            do {
                jadwalList.add(new Jadwal(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        adapter.notifyDataSetChanged();
    }

    private void showFormDialog(Jadwal jadwal) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(jadwal == null ? "Tambah Jadwal" : "Edit Jadwal");

        final android.view.View view = getLayoutInflater().inflate(R.layout.dialog_jadwal, null);
        builder.setView(view);

        EditText etHari = view.findViewById(R.id.etHari);
        EditText etJam = view.findViewById(R.id.etJam); // Format: HH:mm
        EditText etMateri = view.findViewById(R.id.etMateri);

        if (jadwal != null) {
            etHari.setText(jadwal.getHari());
            etJam.setText(jadwal.getJam());
            etMateri.setText(jadwal.getMateri());
        }

        builder.setPositiveButton("Simpan", (dialog, which) -> {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DBHelper.COL_JADWAL_HARI, etHari.getText().toString());
            values.put(DBHelper.COL_JADWAL_JAM, etJam.getText().toString());
            values.put(DBHelper.COL_JADWAL_MATERI, etMateri.getText().toString());

            if (jadwal == null) {
                db.insert(DBHelper.TABLE_JADWAL, null, values);
            } else {
                db.update(DBHelper.TABLE_JADWAL, values, "id=?", new String[]{String.valueOf(jadwal.getId())});
            }
            loadJadwal();

            // Set reminder notifikasi
            setReminder(etHari.getText().toString(), etJam.getText().toString(), etMateri.getText().toString());
        });
        builder.setNegativeButton("Batal", null);
        builder.show();
    }

    private void setReminder(String hari, String jam, String materi) {
        try {
            String[] parts = jam.split(":");
            int hour = Integer.parseInt(parts[0]);
            int minute = Integer.parseInt(parts[1]);

            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, hour);
            cal.set(Calendar.MINUTE, minute);
            cal.set(Calendar.SECOND, 0);

            Intent intent = new Intent(this, ReminderReceiver.class);
            intent.putExtra("materi", materi);
            PendingIntent pi = PendingIntent.getBroadcast(
                    this,
                    (int) System.currentTimeMillis(),
                    intent,
                    PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager am = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            if (am != null) {
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
                    if (am.canScheduleExactAlarms()) {
                        am.setExact(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pi);
                    } else {
                        // Minta permission ke user jika belum diizinkan
                        android.content.Intent permIntent = new android.content.Intent(android.provider.Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
                        startActivity(permIntent);
                    }
                } else {
                    am.setExact(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pi);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
