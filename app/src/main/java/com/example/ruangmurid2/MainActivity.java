package com.example.ruangmurid2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ruangmurid2.R;
import com.example.ruangmurid2.activities.LoginActivity;
import com.example.ruangmurid2.activities.MateriActivity;
import com.example.ruangmurid2.utils.SessionManager;

public class MainActivity extends AppCompatActivity {
    SessionManager session;
    TextView tvWelcome;
    Button btnMateri, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        session = new SessionManager(this);

        if (!session.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        }

        tvWelcome = findViewById(R.id.tvWelcome);
        btnMateri = findViewById(R.id.btnMateri);
        btnLogout = findViewById(R.id.btnLogout);

        tvWelcome.setText("Selamat datang, " + session.getUsername());

        btnMateri.setOnClickListener(v ->
                startActivity(new Intent(this, MateriActivity.class)));

        btnLogout.setOnClickListener(v -> {
            session.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
