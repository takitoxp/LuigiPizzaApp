package com.example.pizzeriacanonprime10barcito.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pizzeriacanonprime10barcito.R;

public class PagoActivity extends AppCompatActivity {

    private Button btnTransferencia, btnTarjeta, btnVolverPago;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pago);

        btnTransferencia = findViewById(R.id.btnTransferencia);
        btnTarjeta = findViewById(R.id.btnTarjeta);
        btnVolverPago = findViewById(R.id.btnVolverPago);

        btnTransferencia.setOnClickListener(v -> {
            Intent intent = new Intent(PagoActivity.this, TransferenciaActivity.class);
            startActivity(intent);
        });

        btnTarjeta.setOnClickListener(v -> {
            // acá luego podés hacer Pago con tarjeta
        });

        btnVolverPago.setOnClickListener(v -> finish());
    }
}
