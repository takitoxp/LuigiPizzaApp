package com.example.pizzeriacanonprime10barcito.activities;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pizzeriacanonprime10barcito.R;
import com.example.pizzeriacanonprime10barcito.dto.ProductoDTO;

import java.util.ArrayList;
import java.util.List;
public class ProductoSeleccionAdapter extends RecyclerView.Adapter<ProductoSeleccionAdapter.ViewHolder> {

    private List<ProductoDTO> listaProductos;

    public ProductoSeleccionAdapter(List<ProductoDTO> listaProductos) {
        this.listaProductos = listaProductos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_producto_seleccion, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ProductoDTO producto = listaProductos.get(position);
        holder.txtNombre.setText(producto.getNombre());
        holder.txtPrecio.setText("$" + producto.getPrecio());
        holder.cbSeleccionar.setChecked(producto.isSeleccionado());

        holder.cbSeleccionar.setOnCheckedChangeListener((buttonView, isChecked) -> {
            producto.setSeleccionado(isChecked);
        });
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtPrecio;
        CheckBox cbSeleccionar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombreProducto);
            txtPrecio = itemView.findViewById(R.id.txtPrecioProducto);
            cbSeleccionar = itemView.findViewById(R.id.cbSeleccionar);
        }
    }

    // Método para obtener los productos seleccionados
    public List<ProductoDTO> getProductosSeleccionados() {
        List<ProductoDTO> seleccionados = new ArrayList<>();
        for (ProductoDTO p : listaProductos) {
            if (p.isSeleccionado()) {
                seleccionados.add(p);
            }
        }
        return seleccionados;
    }
}
