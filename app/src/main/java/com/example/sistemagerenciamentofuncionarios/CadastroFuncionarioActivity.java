package com.example.sistemagerenciamentofuncionarios;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.sistemagerenciamentofuncionarios.model.Funcionario;
import com.example.sistemagerenciamentofuncionarios.webservice.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CadastroFuncionarioActivity extends AppCompatActivity {

    ImageButton btnVoltarCadastroFunc;
    EditText edtNome,edtIdade,edtCargo,edtTelefone;
    Button btnSalvar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_funcionario);

        btnVoltarCadastroFunc = findViewById(R.id.btnVoltar);

        edtNome = findViewById(R.id.edtNomeEditar);
        edtIdade = findViewById(R.id.edtIdadeEditar);
        edtCargo = findViewById(R.id.edtCargoEditar);
        edtTelefone = findViewById(R.id.edtTelefoneEditar);

        btnSalvar = findViewById(R.id.btnSalvarEdicao);

        btnVoltarCadastroFunc.setOnClickListener(v -> {

            Intent intent = new Intent(
                    CadastroFuncionarioActivity.this,
                    ListaFuncionariosActivity.class
            );

            startActivity(intent);
            finish();
        });

        btnSalvar.setOnClickListener(v -> {

            Funcionario funcionario =
                    new Funcionario();

            funcionario.setNome(
                    edtNome.getText().toString()
            );

            funcionario.setIdade(
                    Integer.parseInt(
                            edtIdade.getText().toString()
                    )
            );

            funcionario.setCargo(
                    edtCargo.getText().toString()
            );

            funcionario.setTelefone(
                    edtTelefone.getText().toString()
            );

            RetrofitClient
                    .getInstance()
                    .getMyApi()
                    .cadastrarFuncionario(funcionario)
                    .enqueue(new Callback<Void>() {

                        @Override
                        public void onResponse(
                                Call<Void> call,
                                Response<Void> response) {

                            Toast.makeText(
                                    CadastroFuncionarioActivity.this,
                                    "Funcionário cadastrado",
                                    Toast.LENGTH_LONG
                            ).show();

                            finish();
                        }

                        @Override
                        public void onFailure(
                                Call<Void> call,
                                Throwable t) {

                            Toast.makeText(
                                    CadastroFuncionarioActivity.this,
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });

        });

    }
}