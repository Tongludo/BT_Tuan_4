package com.example.voductong_2337_bttaomanhinh;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    TextView detailTitle, detailDescription;
    Button backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        detailTitle = findViewById(R.id.detailTitle);
        detailDescription = findViewById(R.id.detailDescription);
        backBtn = findViewById(R.id.backBtn);

        String title = getIntent().getStringExtra("title");
        String description = getIntent().getStringExtra("description");

        detailTitle.setText(title);
        detailDescription.setText(description);

        backBtn.setOnClickListener(v -> finish());
    }
}