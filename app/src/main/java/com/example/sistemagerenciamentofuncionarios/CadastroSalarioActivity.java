package com.example.sistemagerenciamentofuncionarios;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.sistemagerenciamentofuncionarios.model.Funcionario;
import com.example.sistemagerenciamentofuncionarios.model.Salario;
import com.example.sistemagerenciamentofuncionarios.webservice.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CadastroSalarioActivity extends AppCompatActivity {

    EditText edtValor, edtBonus, edtDataPagamento;

    Button btnSalvarSalario;
    ImageButton btnVoltar;
    Spinner spFuncionario;

    ArrayList<Funcionario> listaFuncionarios =
            new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_salario);

        edtValor = findViewById(R.id.edtValor);
        edtBonus = findViewById(R.id.edtBonus);
        edtDataPagamento = findViewById(R.id.edtDataPagamento);

        btnSalvarSalario = findViewById(R.id.btnSalvarSalario);
        btnVoltar = findViewById(R.id.btnVoltar);

        spFuncionario = findViewById(R.id.spFuncionario);

        carregarFuncionarios();

        btnVoltar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    CadastroSalarioActivity.this,
                    ListaSalariosActivity.class
            );

            startActivity(intent);
            finish();
        });

        btnSalvarSalario.setOnClickListener(v -> {

            Funcionario funcionarioSelecionado =
                    listaFuncionarios.get(
                            spFuncionario.getSelectedItemPosition()
                    );

            Salario salario = new Salario();

            salario.setFuncionario_id(
                    funcionarioSelecionado.getId()
            );

            salario.setValor(
                    Double.parseDouble(
                            edtValor.getText().toString()
                    )
            );

            salario.setBonus(
                    Double.parseDouble(
                            edtBonus.getText().toString()
                    )
            );

            salario.setDataPagamento(
                    edtDataPagamento.getText().toString()
            );


            RetrofitClient
                    .getInstance()
                    .getMyApi()
                    .cadastrarSalario(salario)
                    .enqueue(new Callback<Void>() {

                        @Override
                        public void onResponse(
                                Call<Void> call,
                                Response<Void> response) {

                            Toast.makeText(
                                    CadastroSalarioActivity.this,
                                    "Salário cadastrado",
                                    Toast.LENGTH_LONG
                            ).show();

                            finish();
                        }

                        @Override
                        public void onFailure(
                                Call<Void> call,
                                Throwable t) {

                            Toast.makeText(
                                    CadastroSalarioActivity.this,
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });
        });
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

                            listaFuncionarios.clear();

                            listaFuncionarios.addAll(
                                    response.body()
                            );

                            ArrayList<String> nomes =
                                    new ArrayList<>();

                            for (Funcionario f : listaFuncionarios) {
                                nomes.add(f.getNome());
                            }

                            ArrayAdapter<String> adapter =
                                    new ArrayAdapter<>(
                                            CadastroSalarioActivity.this,
                                            android.R.layout.simple_spinner_item,
                                            nomes
                                    );

                            adapter.setDropDownViewResource(
                                    android.R.layout.simple_spinner_dropdown_item
                            );

                            spFuncionario.setAdapter(adapter);
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<List<Funcionario>> call,
                            Throwable t) {

                        Toast.makeText(
                                CadastroSalarioActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}