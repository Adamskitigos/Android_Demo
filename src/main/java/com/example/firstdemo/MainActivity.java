package com.example.firstdemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Déclaration des variables pour les vues
    private TextView tvNum1, tvNum2, tvResult;
    private Button btnAdd, btnSub, btnMul, btnGenerate;

    // Variables pour stocker les valeurs numériques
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

        // 2. Générer les nombres au démarrage
        genererNombres();

        // 3. Programmer le bouton "Générer"
        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                genererNombres();
            }
        });

        // 4. Programmer les boutons d'opération (+, -, x)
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

    // Méthode pour générer deux nombres aléatoires entre 111 et 999
    private void genererNombres() {
        Random random = new Random();

        // Formule : random.nextInt(max - min + 1) + min
        // Ici min = 111, max = 999 -> (999 - 111 + 1) = 889
        number1 = random.nextInt(889) + 111;
        number2 = random.nextInt(889) + 111;

        // Affichage dans les TextView
        tvNum1.setText(String.valueOf(number1));
        tvNum2.setText(String.valueOf(number2));

        // Réinitialiser le texte du résultat
        tvResult.setText("?");
    }
}