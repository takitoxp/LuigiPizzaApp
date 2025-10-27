    package com.example.pizzeriacanonprime10barcito.activities;

    import android.content.Intent;
    import android.os.Bundle;
    import android.widget.Button;
    import android.widget.Toast;

    import androidx.appcompat.app.AppCompatActivity;
    import androidx.recyclerview.widget.LinearLayoutManager;
    import androidx.recyclerview.widget.RecyclerView;

    import com.example.pizzeriacanonprime10barcito.R;
    import com.example.pizzeriacanonprime10barcito.api.PedidoApi;
    import com.example.pizzeriacanonprime10barcito.dto.PedidoDTO;
    import com.example.pizzeriacanonprime10barcito.retroFit.RetrofitClient;

    import retrofit2.Callback;
    import java.util.List;

    import retrofit2.Call;
    import retrofit2.Response;

    public class PedidosActivity extends AppCompatActivity {
        private RecyclerView recyclerPedidos;
        private PedidoAdapter adapter;
        private PedidoApi pedidoApi;
        private Button btnVolverPedidos;
        private Button btnCrearPedido;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_pedidos);
            // RecyclerView
            recyclerPedidos = findViewById(R.id.recyclerPedidos);
            recyclerPedidos.setLayoutManager(new LinearLayoutManager(this));

            btnVolverPedidos = findViewById(R.id.btnVolverPedidos);
            btnCrearPedido = findViewById(R.id.btnCrearPedido);
            Button btnRecargar = findViewById(R.id.btnRecargar);
            btnRecargar.setOnClickListener(v -> {
                cargarPedidos(); // solo vuelve a pedir los datos y refresca el RecyclerView
            });
            pedidoApi = RetrofitClient.getClient().create(PedidoApi.class);
            // Volver al Home
            btnVolverPedidos.setOnClickListener(v -> finish());
            cargarPedidos();
            // Ir a la pantalla de crear pedido
            btnCrearPedido.setOnClickListener(v -> {
                Intent intent = new Intent(PedidosActivity.this, CrearPedidoActivity.class);
                startActivity(intent);

            });
        }
        private void cargarPedidos() {
            Call<List<PedidoDTO>> call = pedidoApi.listarPedidos();
            call.enqueue(new Callback<List<PedidoDTO>>() {
                @Override
                public void onResponse(Call<List<PedidoDTO>> call, Response<List<PedidoDTO>> response) {
                    if(response.isSuccessful() && response.body() != null){
                        adapter = new PedidoAdapter(PedidosActivity.this, response.body());

                        recyclerPedidos.setAdapter(adapter);
                    } else {
                        Toast.makeText(PedidosActivity.this, "Error al cargar pedidos", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<List<PedidoDTO>> call, Throwable t) {
                    Toast.makeText(PedidosActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                }
            });
        }

    }
