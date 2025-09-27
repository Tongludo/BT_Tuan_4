package com.example.voductong_2337_bttaomanhinh;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout monToan, monVan, monAnh, monTheDuc;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        monToan = findViewById(R.id.monToan);
        monVan = findViewById(R.id.monVan);
        monAnh = findViewById(R.id.monAnh);
        monTheDuc = findViewById(R.id.monTheDuc);
        btnLogout = findViewById(R.id.btnLogout);

        monToan.setOnClickListener(v -> openDetail("Toán", "Môn Toán – học tại phòng A1\nGiảng viên: Thầy Nam"));
        monVan.setOnClickListener(v -> openDetail("Văn", "Môn Văn – học tại phòng B2\nGiảng viên: Cô Hoa"));
        monAnh.setOnClickListener(v -> openDetail("Tiếng Anh", "Môn Tiếng Anh – học tại phòng C3\nGiảng viên: Cô Lan"));
        monTheDuc.setOnClickListener(v -> openDetail("Thể dục", "Môn Thể dục – học tại sân vận động\nGiảng viên: Thầy Hùng"));

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void openDetail(String title, String description) {
        Intent i = new Intent(this, DetailActivity.class);
        i.putExtra("title", title);
        i.putExtra("description", description);
        startActivity(i);
    }
}
