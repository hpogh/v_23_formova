package com.example.formova_23;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UserProfileActivity extends AppCompatActivity {
    private ImageButton btnBack;
    private Button btnReset;
    private TextView tvHello;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);

        btnBack = findViewById(R.id.btnBack);
        btnReset = findViewById(R.id.btnReset);
        tvHello = findViewById(R.id.tvHello);

        // Edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root_view), (v, insets) -> {
            android.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(v.getPaddingLeft(), bars.top, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        });

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        String login = dbHelper.getLogin();
        tvHello.setText("Привет, " + login + "!");

        btnBack.setOnClickListener(v -> finish());

        btnReset.setOnClickListener(v -> {
            Toast.makeText(this, "Настройки сброшены", Toast.LENGTH_SHORT).show();
        });
    }
}