package com.example.firstdemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvNum1, tvNum2, tvResult;
    private Button btnAdd, btnSub, btnMul, btnGenerate;

    private int number1, number2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Récupération des vues (Liaison avec le XML)
        tvNum1 = findViewById(R.id.tv_num1);
        tvNum2 = findViewById(R.id.tv_num2);
        tvResult = findViewById(R.id.tv_result);
        btnAdd = findViewById(R.id.btn_add);
        btnSub = findViewById(R.id.btn_sub);
        btnMul = findViewById(R.id.btn_mul);
        btnGenerate = findViewById(R.id.btn_generate);

        genererNombres();

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                genererNombres();
            }
        });

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int res = number1 + number2;
                tvResult.setText("Résultat : " + res); //
            }
        });

        btnSub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int res = number1 - number2;
                tvResult.setText("Résultat : " + res);
            }
        });

        btnMul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int res = number1 * number2;
                tvResult.setText("Résultat : " + res);
            }
        });
    }

    private void genererNombres() {
        Random random = new Random();

        number1 = random.nextInt(889) + 111;
        number2 = random.nextInt(889) + 111;

        tvNum1.setText(String.valueOf(number1));
        tvNum2.setText(String.valueOf(number2));

        tvResult.setText("?");
    }
}