package com.example.pizzeriacanonprime10barcito.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pizzeriacanonprime10barcito.R;

public class HomeActivity extends AppCompatActivity {

    private Button btnProductos, btnPedidos, btnPago;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);

        // Referencias a los botones
        btnProductos = findViewById(R.id.btnProductos);
        btnPedidos = findViewById(R.id.btnPedidos);


        // Navegación a Productos
        btnProductos.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ProductosActivity.class);
            startActivity(intent);
        });

        // Navegación a Pedidos


        btnPedidos.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, PedidosActivity.class);
            startActivity(intent);
        });


        // Navegación a Pago
    }
}
