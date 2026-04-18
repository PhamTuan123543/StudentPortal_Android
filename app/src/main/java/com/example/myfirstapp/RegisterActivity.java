package com.example.myfirstapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register); // Kết nối với file giao diện dài lúc nãy

        // Code để nút "Quay lại" hoạt động
        TextView btnBack = findViewById(R.id.btnBackToLogin);
        btnBack.setOnClickListener(v -> {
            finish(); // Đóng màn hình này để quay về màn đăng nhập
        });
    }
}