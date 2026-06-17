package com.example.sistemagerenciamentofuncionarios;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity {

    Button btnSair, btnFuncionarios,btnSalarios;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

         btnSair = findViewById(R.id.btnSair);
         btnFuncionarios = findViewById(R.id.btnFuncionarios);
         btnSalarios = findViewById(R.id.btnSalarios);

         btnFuncionarios.setOnClickListener(v -> {
             Intent intent = new Intent(HomeActivity.this,ListaFuncionariosActivity.class);
             startActivity(intent);
         });

        btnSalarios.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this,ListaSalariosActivity.class);
            startActivity(intent);
        });


        btnSair.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}