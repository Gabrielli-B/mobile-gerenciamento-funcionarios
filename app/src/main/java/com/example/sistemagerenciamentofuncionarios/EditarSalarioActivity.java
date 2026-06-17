package com.example.sistemagerenciamentofuncionarios;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.sistemagerenciamentofuncionarios.model.Salario;
import com.example.sistemagerenciamentofuncionarios.webservice.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EditarSalarioActivity extends AppCompatActivity {

    ImageButton btnVoltar;

    EditText edtValor, edtBonus, edtDataPagamento;

    Button btnAtualizar;

    int idSalario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_salario);

        btnVoltar = findViewById(R.id.btnVoltar);

        edtValor = findViewById(R.id.edtValor);
        edtBonus = findViewById(R.id.edtBonus);
        edtDataPagamento = findViewById(R.id.edtDataPagamento);

        btnAtualizar = findViewById(R.id.btnSalvarSalario);

        Intent dados = getIntent();

        idSalario = dados.getIntExtra("id", 0);

        edtValor.setText(
                String.valueOf(
                        dados.getDoubleExtra("valor", 0)
                )
        );

        edtBonus.setText(
                String.valueOf(
                        dados.getDoubleExtra("bonus", 0)
                )
        );

        edtDataPagamento.setText(
                dados.getStringExtra("dataPagamento")
        );

        btnAtualizar.setOnClickListener(v -> {

            Salario salario = new Salario();

            salario.setId(idSalario);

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
                    .atualizarSalario(salario)
                    .enqueue(new Callback<Void>() {

                        @Override
                        public void onResponse(
                                Call<Void> call,
                                Response<Void> response) {

                            Toast.makeText(
                                    EditarSalarioActivity.this,
                                    "Salário atualizado",
                                    Toast.LENGTH_LONG
                            ).show();

                            finish();
                        }

                        @Override
                        public void onFailure(
                                Call<Void> call,
                                Throwable t) {

                            Toast.makeText(
                                    EditarSalarioActivity.this,
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });
        });

        btnVoltar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    EditarSalarioActivity.this,
                    ListaSalariosActivity.class
            );

            startActivity(intent);
            finish();
        });
    }
}