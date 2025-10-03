package com.example.ruangmurid2.activities;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ruangmurid2.R;
import com.example.ruangmurid2.database.DBHelper;

public class RegisterActivity extends AppCompatActivity {
    EditText etUser, etPass;
    Button btnRegister;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        dbHelper = new DBHelper(this);
        etUser = findViewById(R.id.etUsername);
        etPass = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String username = etUser.getText().toString();
            String password = etPass.getText().toString();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Isi semua field!", Toast.LENGTH_SHORT).show();
                return;
            }

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DBHelper.COL_USERNAME, username);
            values.put(DBHelper.COL_PASSWORD, password);

            long result = db.insert(DBHelper.TABLE_USERS, null, values);
            if (result != -1) {
                Toast.makeText(this, "Registrasi sukses!", Toast.LENGTH_SHORT).show();
                finish(); // kembali ke LoginActivity
            } else {
                Toast.makeText(this, "Gagal, username sudah ada", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
