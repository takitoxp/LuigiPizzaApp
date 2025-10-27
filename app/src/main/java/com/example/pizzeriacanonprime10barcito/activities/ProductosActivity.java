package com.example.pizzeriacanonprime10barcito.activities;
// Solo estos imports necesarios
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pizzeriacanonprime10barcito.api.ProductoApi;
import com.example.pizzeriacanonprime10barcito.dto.ProductoDTO;
import com.example.pizzeriacanonprime10barcito.retroFit.RetrofitClient;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.example.pizzeriacanonprime10barcito.R;

public class ProductosActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductoAdapter adapter;
    private ProductoApi productoApi;
    private Button btnCrearProducto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_productos); // <- asegurate de que sea este

        recyclerView = findViewById(R.id.recyclerProductos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        Button btnVolver = findViewById(R.id.btnVolver);
        btnCrearProducto = findViewById(R.id.btnCrearProducto);
        btnCrearProducto.setOnClickListener(v -> {
            Intent intent = new Intent(ProductosActivity.this, CrearProductoActivity.class);
            startActivity(intent);
        });
        Button btnRecargar = findViewById(R.id.btnRecargar);
        btnRecargar.setOnClickListener(v -> {
            listarProductos(); // solo vuelve a pedir los datos y refresca el RecyclerView
        });
        btnVolver.setOnClickListener(v -> finish());
        productoApi = RetrofitClient.getClient().create(ProductoApi.class);
        listarProductos();
    }

    private void listarProductos() {
        Call<List<ProductoDTO>> call = productoApi.listarProductos();
        call.enqueue(new Callback<List<ProductoDTO>>() {
            @Override
            public void onResponse(Call<List<ProductoDTO>> call, Response<List<ProductoDTO>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter = new ProductoAdapter(response.body());
                    recyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(ProductosActivity.this, "Error al obtener productos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<ProductoDTO>> call, Throwable t) {
                Toast.makeText(ProductosActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
