package com.example.ruangmurid2.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ruangmurid2.R;
import com.example.ruangmurid2.utils.SessionManager;

public class ProfileActivity extends AppCompatActivity {
    TextView tvWelcome;
    Button btnMateri, btnForum, btnJadwal, btnLogout;
    SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        session = new SessionManager(this);

        if (!session.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        }

        tvWelcome = findViewById(R.id.tvWelcome);
        btnMateri = findViewById(R.id.btnMateri);
        btnForum = findViewById(R.id.btnForum);
        btnJadwal = findViewById(R.id.btnJadwal);
        btnLogout = findViewById(R.id.btnLogout);

        tvWelcome.setText("Selamat datang, " + session.getUsername());

        btnMateri.setOnClickListener(v ->
                startActivity(new Intent(this, MateriActivity.class)));

        btnForum.setOnClickListener(v ->
                startActivity(new Intent(this, ForumActivity.class)));

        btnJadwal.setOnClickListener(v ->
                startActivity(new Intent(this, JadwalActivity.class)));

        btnLogout.setOnClickListener(v -> {
            session.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
