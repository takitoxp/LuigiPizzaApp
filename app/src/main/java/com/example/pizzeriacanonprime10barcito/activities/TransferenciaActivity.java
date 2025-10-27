package com.example.pizzeriacanonprime10barcito.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pizzeriacanonprime10barcito.R;

public class TransferenciaActivity extends AppCompatActivity {

    private Button btnConfirmarTransferencia, btnVolverTransferencia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.transferencia);

        btnConfirmarTransferencia = findViewById(R.id.btnConfirmarTransferencia);
        btnVolverTransferencia = findViewById(R.id.btnVolverTransferencia);

        btnConfirmarTransferencia.setOnClickListener(v ->
                Toast.makeText(this, "Transferencia confirmada", Toast.LENGTH_SHORT).show()
        );

        btnVolverTransferencia.setOnClickListener(v -> finish());
    }
}
