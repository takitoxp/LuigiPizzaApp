package com.example.pizzeriacanonprime10barcito.activities;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pizzeriacanonprime10barcito.R;
import com.example.pizzeriacanonprime10barcito.api.PedidoApi;
import com.example.pizzeriacanonprime10barcito.api.ProductoApi;
import com.example.pizzeriacanonprime10barcito.dto.PedidoDTO;
import com.example.pizzeriacanonprime10barcito.dto.ProductoDTO;
import com.example.pizzeriacanonprime10barcito.retroFit.RetrofitClient;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CrearPedidoActivity extends AppCompatActivity {

    private RecyclerView recyclerProductos;
    private ProductoSeleccionAdapter adapter;
    private ProductoApi productoApi;
    private PedidoApi pedidoApi;
    private Button btnEnviarPedido;
    private EditText edtCliente;
    private EditText edtDireccion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_pedido);

        recyclerProductos = findViewById(R.id.recyclerProductosPedido);
        recyclerProductos.setLayoutManager(new LinearLayoutManager(this));
        Button btnVolver = findViewById(R.id.btnVolver);
        btnEnviarPedido = findViewById(R.id.btnEnviarPedido);

        productoApi = RetrofitClient.getClient().create(ProductoApi.class);
        pedidoApi = RetrofitClient.getClient().create(PedidoApi.class);
        cargarProductos();
        btnEnviarPedido.setOnClickListener(v -> enviarPedido());

        btnVolver.setOnClickListener(v -> finish());

        cargarProductos();

    }
    private void enviarPedido() {
        if(adapter == null) return;

        List<ProductoDTO> seleccionados = adapter.getProductosSeleccionados();
        if(seleccionados.isEmpty()){
            Toast.makeText(this, "Seleccioná al menos un producto", Toast.LENGTH_SHORT).show();
            return;
        }

// Dentro de onCreate
        edtCliente = findViewById(R.id.edtCliente);
        edtDireccion = findViewById(R.id.edtDireccion);

        String cliente = edtCliente.getText().toString().trim();
        String direccion = edtDireccion.getText().toString().trim();

        if(cliente.isEmpty() || direccion.isEmpty()){
            Toast.makeText(this, "Completá todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        double total = 0;
        for(ProductoDTO p : seleccionados) total += p.getPrecio();

        // Armar el PedidoDTO
        PedidoDTO pedido = new PedidoDTO(cliente , direccion, total, "CREADO");

        // Llamada a la API
        Call<PedidoDTO> call = pedidoApi.crearPedido(pedido);
        call.enqueue(new Callback<PedidoDTO>() {
            @Override
            public void onResponse(Call<PedidoDTO> call, Response<PedidoDTO> response) {
                if(response.isSuccessful()){
                    Toast.makeText(CrearPedidoActivity.this, "Pedido creado con éxito!", Toast.LENGTH_SHORT).show();
                    // Limpiar selección
                    for(ProductoDTO p : seleccionados) p.setSeleccionado(false);
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(CrearPedidoActivity.this, "Error al crear pedido", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<PedidoDTO> call, Throwable t) {
                Toast.makeText(CrearPedidoActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void cargarProductos() {
        Call<List<ProductoDTO>> call = productoApi.listarProductos();
        call.enqueue(new Callback<List<ProductoDTO>>() {
            @Override
            public void onResponse(Call<List<ProductoDTO>> call, Response<List<ProductoDTO>> response) {
                if(response.isSuccessful() && response.body() != null){
                    adapter = new ProductoSeleccionAdapter(response.body());
                    recyclerProductos.setAdapter(adapter);
                } else {
                    Toast.makeText(CrearPedidoActivity.this, "Error al cargar productos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<ProductoDTO>> call, Throwable t) {
                Toast.makeText(CrearPedidoActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }

}

