package com.example.ruangmurid2.activities;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ruangmurid2.R;
import com.example.ruangmurid2.database.DBHelper;
import com.example.ruangmurid2.utils.SessionManager;

public class LoginActivity extends AppCompatActivity {
    EditText etUser, etPass;
    Button btnLogin, btnRegister;
    DBHelper dbHelper;
    SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DBHelper(this);
        session = new SessionManager(this);

        etUser = findViewById(R.id.etUsername);
        etPass = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        // Cek session
        if (session.isLoggedIn()) {
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        }

        btnLogin.setOnClickListener(v -> {
            String username = etUser.getText().toString();
            String password = etPass.getText().toString();

            SQLiteDatabase db = dbHelper.getReadableDatabase();
            Cursor cursor = db.rawQuery("SELECT * FROM " + DBHelper.TABLE_USERS +
                    " WHERE username=? AND password=?", new String[]{username, password});
            if (cursor.moveToFirst()) {
                session.login(username);
                Toast.makeText(this, "Login sukses!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, ProfileActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Username/Password salah", Toast.LENGTH_SHORT).show();
            }
            cursor.close();
        });

        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }
}
