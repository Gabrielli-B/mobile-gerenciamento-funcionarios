package com.example.sistemagerenciamentofuncionarios;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sistemagerenciamentofuncionarios.model.Usuario;
import com.example.sistemagerenciamentofuncionarios.webservice.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    EditText edtEmail, edtSenha;
    TextView txtCadastro;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtEmailLogin);
        edtSenha = findViewById(R.id.edtSenhaLogin);
        btnLogin = findViewById(R.id.btnLogin);

        txtCadastro = findViewById(R.id.txtCadastro);

        btnLogin.setOnClickListener(v -> {

            Usuario usuario = new Usuario();

            usuario.setEmail(
                    edtEmail.getText().toString()
            );

            usuario.setSenha(
                    edtSenha.getText().toString()
            );

            RetrofitClient
                    .getInstance()
                    .getMyApi()
                    .login(usuario)
                    .enqueue(new Callback<Usuario>() {

                        @Override
                        public void onResponse(
                                Call<Usuario> call,
                                Response<Usuario> response) {

                            if(response.isSuccessful()){

                                Toast.makeText(
                                        LoginActivity.this,
                                        "Login realizado!",
                                        Toast.LENGTH_LONG
                                ).show();

                                Intent intent = new Intent(
                                        LoginActivity.this,
                                        HomeActivity.class
                                );

                                startActivity(intent);
                                finish();

                            }

                        }

                        @Override
                        public void onFailure(
                                Call<Usuario> call,
                                Throwable t) {

                                t.printStackTrace();

                                Toast.makeText(
                                    LoginActivity.this,
                                    "Erro: " + t.getMessage(),
                                    Toast.LENGTH_LONG
                                ).show();

                        }
                    });

        });

        txtCadastro.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, CadastroUsuarioActivity.class);
            startActivity(intent);
        });
    }
}