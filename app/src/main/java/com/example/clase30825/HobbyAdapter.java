package com.example.clase30825;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HobbyAdapter extends RecyclerView.Adapter<HobbyAdapter.Holder> {

    public interface HobbyListener {
        void onEdit(Hobby hobby);
        void onDelete(Hobby hobby);
    }

    private List<Hobby> items = new ArrayList<>();
    private HobbyListener listener;

    public HobbyAdapter(HobbyListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Hobby> list) {
        this.items = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hobby, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Hobby h = items.get(position);
        holder.tvNombre.setText(h.getNombre());
        holder.tvDificultad.setText(h.getDificultad());
        holder.btnEdit.setOnClickListener(v -> listener.onEdit(h));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(h));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDificultad;
        Button btnEdit, btnDelete;
        Holder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDificultad = itemView.findViewById(R.id.tvDificultad);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}

