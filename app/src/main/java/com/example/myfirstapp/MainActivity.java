package com.example.myfirstapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Tìm chữ "Đăng ký mới" dựa trên ID txtRegister (nhớ kiểm tra ID này bên XML nhé)
        TextView txtRegister = findViewById(R.id.txtRegister);

        // 2. Thiết lập sự kiện khi nhấn vào
        txtRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lệnh chuyển từ MainActivity sang RegisterActivity
                Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
        // 3. Xử lý nút ĐĂNG NHẬP để vào Trang chủ
        Button btnLogin = findViewById(R.id.btnLogin); // Nhớ kiểm tra ID này bên activity_main.xml
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lệnh chuyển từ Đăng nhập sang Trang chủ
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                startActivity(intent);

                // (Tùy chọn) Đóng màn hình đăng nhập để không quay lại được bằng nút Back
                finish();
            }
        });
    }
}