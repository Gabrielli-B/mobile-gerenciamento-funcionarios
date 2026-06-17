package com.example.sistemagerenciamentofuncionarios;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.sistemagerenciamentofuncionarios.model.Usuario;
import com.example.sistemagerenciamentofuncionarios.webservice.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CadastroUsuarioActivity extends AppCompatActivity {

    EditText edtNome, edtEmail,edtSenha;
    TextView txtEntrar;
    Button btnCadastro;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_usuario);

        edtNome = findViewById(R.id.edtNomeEditar);
        edtEmail = findViewById(R.id.edtEmailCadastro);
        edtSenha = findViewById(R.id.edtSenhaCadastro);
        btnCadastro = findViewById(R.id.btnCadastro);
        
        txtEntrar = findViewById(R.id.txtEntrar);


        btnCadastro.setOnClickListener(v -> {

            Usuario usuario = new Usuario();

            usuario.setNome(
                    edtNome.getText().toString()
            );

            usuario.setEmail(
                    edtEmail.getText().toString()
            );

            usuario.setSenha(
                    edtSenha.getText().toString()
            );

            RetrofitClient
                    .getInstance()
                    .getMyApi()
                    .cadastro(usuario)
                    .enqueue(new Callback<Usuario>() {

                        @Override
                        public void onResponse(
                                Call<Usuario> call,
                                Response<Usuario> response) {

                            Toast.makeText(
                                    CadastroUsuarioActivity.this,
                                    "Usuário cadastrado!",
                                    Toast.LENGTH_LONG
                            ).show();

                        }

                        @Override
                        public void onFailure(
                                Call<Usuario> call,
                                Throwable t) {

                            t.printStackTrace();

                            Toast.makeText(
                                    CadastroUsuarioActivity.this,
                                    "Erro: " + t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }

            });
        });

        txtEntrar.setOnClickListener(v -> {
            Intent intent = new Intent(CadastroUsuarioActivity.this, LoginActivity.class);
            startActivity(intent);
        });
    }
}