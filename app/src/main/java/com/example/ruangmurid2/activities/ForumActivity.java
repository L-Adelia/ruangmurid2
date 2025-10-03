package com.example.ruangmurid2.activities;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ruangmurid2.R;
import com.example.ruangmurid2.database.DBHelper;
import com.example.ruangmurid2.utils.SessionManager;

public class ForumActivity extends AppCompatActivity {
    DBHelper dbHelper;
    SessionManager session;
    EditText etKomentar;
    Button btnKirim;
    ListView lvForum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forum);

        dbHelper = new DBHelper(this);
        session = new SessionManager(this);

        etKomentar = findViewById(R.id.etKomentar);
        btnKirim = findViewById(R.id.btnKirim);
        lvForum = findViewById(R.id.lvForum);

        btnKirim.setOnClickListener(v -> {
            String komentar = etKomentar.getText().toString().trim();
            if (!komentar.isEmpty()) {
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put(DBHelper.COL_FORUM_USER, session.getUsername());
                values.put(DBHelper.COL_FORUM_KOMENTAR, komentar);
                long result = db.insert(DBHelper.TABLE_FORUM, null, values);

                if (result != -1) {
                    etKomentar.setText("");
                    loadForum();
                } else {
                    Toast.makeText(this, "Gagal menambahkan komentar!", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Komentar tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            }
        });

        loadForum();
    }

    private void loadForum() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // ✅ alias id menjadi _id agar SimpleCursorAdapter tidak crash
        String query = "SELECT " + DBHelper.COL_FORUM_ID + " AS _id, " +
                DBHelper.COL_FORUM_USER + ", " +
                DBHelper.COL_FORUM_KOMENTAR +
                " FROM " + DBHelper.TABLE_FORUM +
                " ORDER BY " + DBHelper.COL_FORUM_ID + " DESC";

        Cursor cursor = db.rawQuery(query, null);

        String[] from = {DBHelper.COL_FORUM_USER, DBHelper.COL_FORUM_KOMENTAR};
        int[] to = {R.id.tvUser, R.id.tvKomentar};

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                R.layout.item_forum,
                cursor,
                from,
                to,
                0
        );

        lvForum.setAdapter(adapter);
    }
}
