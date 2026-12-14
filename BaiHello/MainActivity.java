package com.example.helloapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button ntuThoat;
    Button nutChao;
    EditText edSayHi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Gan cac thanh phan giao dien ben XML sang bien Java de xu ly
        ntuThoat = findViewById(R.id.btnThoat);
        // btnThoat la id khai bao o layout XML, con ntuThoat la bien dung trong code
        nutChao = findViewById(R.id.btnChao);
        edSayHi = findViewById(R.id.edHienChaoHoi);

        // Xu ly su kien khi nguoi dung bam nut
        nutChao.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ten = "TungLe";
                edSayHi.setText("Xin chao " + ten);
            }
        });

        ntuThoat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
