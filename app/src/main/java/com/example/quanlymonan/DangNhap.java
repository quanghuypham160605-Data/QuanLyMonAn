package com.example.quanlymonan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class DangNhap extends AppCompatActivity {

    Button btnlogin;
    EditText txtdangnhap, txtmatkhau;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dang_nhap);

        // Anh xa
        btnlogin = findViewById(R.id.btnlogin);
        txtdangnhap = findViewById(R.id.txtdangnhap);
        txtmatkhau = findViewById(R.id.txtmatkhau);

        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = txtdangnhap.getText().toString().trim();
                String pass = txtmatkhau.getText().toString().trim();

                if (user.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(DangNhap.this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (user.equals("phamhuy") && pass.equals("123456")) {
                    Toast.makeText(DangNhap.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(DangNhap.this, MainActivity.class));
                    finish();
                } else {
                    Toast.makeText(DangNhap.this, "Tên đăng nhập hoặc mật khẩu không chính xác", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}