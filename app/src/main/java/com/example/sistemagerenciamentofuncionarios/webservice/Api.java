package com.example.sistemagerenciamentofuncionarios.webservice;

import com.example.sistemagerenciamentofuncionarios.model.Funcionario;
import com.example.sistemagerenciamentofuncionarios.model.Salario;
import com.example.sistemagerenciamentofuncionarios.model.Usuario;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface Api {

    String BASE_URL =
            "http://10.0.2.2/sistema_funcionarios/";

    @POST("login.php")
    Call<Usuario> login(
            @Body Usuario usuario
    );

    @POST("cadastro.php")
    Call<Usuario> cadastro(
            @Body Usuario usuario
    );

    @POST("cadastrarFuncionario.php")
    Call<Void> cadastrarFuncionario(
            @Body Funcionario funcionario
    );
    @GET("listarFuncionarios.php")
    Call<List<Funcionario>> listarFuncionarios();
    @POST("atualizarFuncionario.php")
    Call<Void> atualizarFuncionario(
            @Body Funcionario funcionario
    );
    @POST("excluirFuncionario.php")
    Call<Void> excluirFuncionario(
            @Body Funcionario funcionario
    );
    @POST("cadastrarSalario.php")
    Call<Void> cadastrarSalario(
            @Body Salario salario
    );

    @GET("listarSalarios.php")
    Call<List<Salario>> listarSalarios();

    @POST("atualizarSalario.php")
    Call<Void> atualizarSalario(
            @Body Salario salario
    );

    @POST("excluirSalario.php")
    Call<Void> excluirSalario(
            @Body Salario salario
    );

}
