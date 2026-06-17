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

import com.example.sistemagerenciamentofuncionarios.EditarSalarioActivity;
import com.example.sistemagerenciamentofuncionarios.R;
import com.example.sistemagerenciamentofuncionarios.model.Salario;
import com.example.sistemagerenciamentofuncionarios.webservice.RetrofitClient;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SalarioAdapter
        extends RecyclerView.Adapter<SalarioAdapter.SalarioViewHolder> {

    private ArrayList<Salario> salarios;

    public SalarioAdapter(ArrayList<Salario> salarios) {
        this.salarios = salarios;
    }

    @NonNull
    @Override
    public SalarioViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(
                        R.layout.activity_item_salario,
                        parent,
                        false
                );

        return new SalarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull SalarioViewHolder holder,
            int position) {

        final int posicao = position;

        Salario salario = salarios.get(posicao);

        holder.tvNome.setText(
                salario.getNomeFuncionario()
        );

        holder.tvSalario.setText(
                "R$ " + salario.getValor()
        );

        holder.tvData.setText(
                salario.getDataPagamento()
        );

        holder.btnEditar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(),
                    EditarSalarioActivity.class
            );

            intent.putExtra("id", salario.getId());
            intent.putExtra("funcionario_id", salario.getFuncionario_id());
            intent.putExtra("nomeFuncionario", salario.getNomeFuncionario());
            intent.putExtra("valor", salario.getValor());
            intent.putExtra("bonus", salario.getBonus());
            intent.putExtra("dataPagamento", salario.getDataPagamento());

            v.getContext().startActivity(intent);

        });

        holder.btnExcluir.setOnClickListener(v -> {
            RetrofitClient
                    .getInstance()
                    .getMyApi()
                    .excluirSalario(salario)
                    .enqueue(new Callback<Void>() {

                        @Override
                        public void onResponse(
                                Call<Void> call,
                                Response<Void> response) {

                            salarios.remove(posicao);

                            notifyItemRemoved(posicao);

                            notifyItemRangeChanged(
                                    posicao,
                                    salarios.size()
                            );

                            Toast.makeText(
                                    v.getContext(),
                                    "Salário excluído",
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
        return salarios.size();
    }

    public static class SalarioViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNome,tvSalario,tvData;
        ImageButton btnEditar,btnExcluir;

        public SalarioViewHolder(
                @NonNull View itemView) {

            super(itemView);

            tvNome = itemView.findViewById(R.id.tvNome);
            tvSalario = itemView.findViewById(R.id.tvSalario);
            tvData = itemView.findViewById(R.id.tvData);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnExcluir = itemView.findViewById(R.id.btnExcluir);
        }
    }
}