package com.example.sistemagerenciamentofuncionarios.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sistemagerenciamentofuncionarios.EditarFuncionarioActivity;
import com.example.sistemagerenciamentofuncionarios.R;
import com.example.sistemagerenciamentofuncionarios.model.Funcionario;
import com.example.sistemagerenciamentofuncionarios.webservice.RetrofitClient;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FuncionarioAdapter
        extends RecyclerView.Adapter<FuncionarioAdapter.FuncionarioViewHolder> {

    private ArrayList<Funcionario> funcionarios;

    public FuncionarioAdapter(ArrayList<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    @NonNull
    @Override
    public FuncionarioViewHolder onCreateViewHolder(

            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_item_funcionario, parent, false);

        return new FuncionarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull FuncionarioViewHolder holder,
            int position) {

        final int posicao = position;
        Funcionario funcionario = funcionarios.get(posicao);



        holder.tvNome.setText(funcionario.getNome());
        holder.tvCargo.setText(funcionario.getCargo());
        holder.tvTelefone.setText(funcionario.getTelefone());
        holder.btnEditar.setOnClickListener(v -> {

        });

        holder.btnEditar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(),
                    EditarFuncionarioActivity.class
            );

            intent.putExtra("id", funcionario.getId());
            intent.putExtra("nome", funcionario.getNome());
            intent.putExtra("idade", funcionario.getIdade());
            intent.putExtra("cargo", funcionario.getCargo());
            intent.putExtra("telefone", funcionario.getTelefone());

            v.getContext().startActivity(intent);
        });

        holder.btnExcluir.setOnClickListener(v -> {

            RetrofitClient
                    .getInstance()
                    .getMyApi()
                    .excluirFuncionario(funcionario)
                    .enqueue(new Callback<Void>() {

                        @Override
                        public void onResponse(
                                Call<Void> call,
                                Response<Void> response) {

                            funcionarios.remove(posicao);

                            notifyItemRemoved(posicao);

                            notifyItemRangeChanged(
                                    posicao,
                                    funcionarios.size()
                            );

                            Toast.makeText(
                                    v.getContext(),
                                    "Funcionário excluído",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }

                        @Override
                        public void onFailure(
                                Call<Void> call,
                                Throwable t) {

                            Toast.makeText(
                                    v.getContext(),
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });
        });
    }

    @Override
    public int getItemCount() {
        return funcionarios.size();
    }

    public static class FuncionarioViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNome,tvCargo,tvTelefone;
        ImageButton btnEditar,btnExcluir;

        public FuncionarioViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNome = itemView.findViewById(R.id.tvNome);
            tvCargo = itemView.findViewById(R.id.tvCargo);
            tvTelefone = itemView.findViewById(R.id.tvTelefone);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnExcluir = itemView.findViewById(R.id.btnExcluir);
        }
    }
}