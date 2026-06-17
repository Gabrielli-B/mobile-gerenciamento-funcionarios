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

public class EditarFuncionarioActivity extends AppCompatActivity {

    ImageButton btnVoltar;

    EditText edtNome, edtIdade,edtCargo,edtTelefone;
    Button btnAtualizar;
    int idFuncionario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_funcionario);

        btnVoltar = findViewById(R.id.btnVoltar);

        edtNome = findViewById(R.id.edtNomeEditar);
        edtIdade = findViewById(R.id.edtIdadeEditar);
        edtCargo = findViewById(R.id.edtCargoEditar);
        edtTelefone = findViewById(R.id.edtTelefoneEditar);

        btnAtualizar = findViewById(R.id.btnSalvarEdicao);

        Intent dados = getIntent();

        idFuncionario = dados.getIntExtra("id", 0);

        edtNome.setText(
                dados.getStringExtra("nome")
        );

        edtIdade.setText(
                String.valueOf(
                        dados.getIntExtra("idade", 0)
                )
        );

        edtCargo.setText(
                dados.getStringExtra("cargo")
        );

        edtTelefone.setText(
                dados.getStringExtra("telefone")
        );


        btnAtualizar.setOnClickListener(v -> {

            Funcionario funcionario = new Funcionario();

            funcionario.setId(idFuncionario);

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
                    .atualizarFuncionario(funcionario)
                    .enqueue(new Callback<Void>() {

                        @Override
                        public void onResponse(
                                Call<Void> call,
                                Response<Void> response) {

                            Toast.makeText(
                                    EditarFuncionarioActivity.this,
                                    "Funcionário atualizado",
                                    Toast.LENGTH_LONG
                            ).show();

                            finish();
                        }

                        @Override
                        public void onFailure(
                                Call<Void> call,
                                Throwable t) {

                            Toast.makeText(
                                    EditarFuncionarioActivity.this,
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });

        });

        btnVoltar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    EditarFuncionarioActivity.this,
                    ListaFuncionariosActivity.class
            );

            startActivity(intent);
            finish();
        });

    }
}