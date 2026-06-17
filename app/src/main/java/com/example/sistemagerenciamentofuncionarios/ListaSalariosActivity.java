package com.example.sistemagerenciamentofuncionarios;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sistemagerenciamentofuncionarios.adapter.SalarioAdapter;
import com.example.sistemagerenciamentofuncionarios.model.Salario;
import com.example.sistemagerenciamentofuncionarios.webservice.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListaSalariosActivity extends AppCompatActivity {

    private RecyclerView rvSalarios;
    private ArrayList<Salario> salarios;
    private SalarioAdapter adapter;

    private Button btnAdicionar;
    private ImageButton btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_salarios);

        rvSalarios = findViewById(R.id.rvSalarios);
        btnVoltar = findViewById(R.id.btnVoltar);
        btnAdicionar = findViewById(R.id.btnAdicionarSalario);

        salarios = new ArrayList<>();

        adapter = new SalarioAdapter(salarios);

        rvSalarios.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvSalarios.setAdapter(adapter);

        carregarSalarios();

        btnVoltar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ListaSalariosActivity.this,
                    HomeActivity.class
            );

            startActivity(intent);
            finish();
        });

        btnAdicionar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ListaSalariosActivity.this,
                    CadastroSalarioActivity.class
            );

            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        carregarSalarios();
    }

    private void carregarSalarios() {

        RetrofitClient
                .getInstance()
                .getMyApi()
                .listarSalarios()
                .enqueue(new Callback<List<Salario>>() {

                    @Override
                    public void onResponse(
                            Call<List<Salario>> call,
                            Response<List<Salario>> response) {

                        if (response.isSuccessful()
                                && response.body() != null) {

                            salarios.clear();

                            salarios.addAll(
                                    response.body()
                            );

                            adapter.notifyDataSetChanged();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<List<Salario>> call,
                            Throwable t) {

                        Toast.makeText(
                                ListaSalariosActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}