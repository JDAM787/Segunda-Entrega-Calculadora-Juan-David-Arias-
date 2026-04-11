package com.example.agenda;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HistorialAdapter extends RecyclerView.Adapter<HistorialAdapter.ViewHolder> {

    private List<HistorialEntry> historial;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(HistorialEntry entry);
    }

    public HistorialAdapter(List<HistorialEntry> historial, OnItemClickListener listener) {
        this.historial = historial;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_historial, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HistorialEntry entry = historial.get(position);
        holder.tvOperacion.setText(entry.getOperacion());
        holder.tvResultado.setText(entry.getResultado());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(entry));
    }

    @Override
    public int getItemCount() {
        return historial.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvOperacion, tvResultado;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOperacion = itemView.findViewById(R.id.tvOperacionHistorial);
            tvResultado = itemView.findViewById(R.id.tvResultadoHistorial);
        }
    }
}
