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

import com.example.sistemagerenciamentofuncionarios.adapter.FuncionarioAdapter;
import com.example.sistemagerenciamentofuncionarios.model.Funcionario;
import com.example.sistemagerenciamentofuncionarios.webservice.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListaFuncionariosActivity extends AppCompatActivity {

    private RecyclerView rvFuncionarios;
    private ArrayList<Funcionario> funcionarios;

    private FuncionarioAdapter adapter;

    ImageButton btnVoltar;
    Button btnAdicionar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_funcionarios);

        rvFuncionarios = findViewById(R.id.rvFuncionarios);
        btnVoltar = findViewById(R.id.btnVoltar);
        btnAdicionar = findViewById(R.id.btnAdicionar);

        funcionarios = new ArrayList<>();

        adapter = new FuncionarioAdapter(funcionarios);

        rvFuncionarios.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvFuncionarios.setAdapter(adapter);

        carregarFuncionarios();

        btnVoltar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ListaFuncionariosActivity.this,
                    HomeActivity.class
            );

            startActivity(intent);
            finish();
        });

        btnAdicionar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ListaFuncionariosActivity.this,
                    CadastroFuncionarioActivity.class
            );

            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        carregarFuncionarios();
    }

    private void carregarFuncionarios() {

        RetrofitClient
                .getInstance()
                .getMyApi()
                .listarFuncionarios()
                .enqueue(new Callback<List<Funcionario>>() {

                    @Override
                    public void onResponse(
                            Call<List<Funcionario>> call,
                            Response<List<Funcionario>> response) {

                        if (response.isSuccessful()
                                && response.body() != null) {

                            funcionarios.clear();

                            funcionarios.addAll(
                                    response.body()
                            );

                            adapter.notifyDataSetChanged();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<List<Funcionario>> call,
                            Throwable t) {

                        Toast.makeText(
                                ListaFuncionariosActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}