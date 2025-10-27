package com.example.pizzeriacanonprime10barcito.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pizzeriacanonprime10barcito.R;
import com.example.pizzeriacanonprime10barcito.api.ProductoApi;
import com.example.pizzeriacanonprime10barcito.retroFit.RetrofitClient;
import com.example.pizzeriacanonprime10barcito.dto.ProductoDTO;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CrearProductoActivity extends AppCompatActivity {

    private EditText etNombre, etPrecio;
    private Button btnCrearProducto;

    private ProductoApi productoApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_producto);

        etNombre = findViewById(R.id.etNombre);
        etPrecio = findViewById(R.id.etPrecio);
        btnCrearProducto = findViewById(R.id.btnCrearProducto);
        Button btnVolver = findViewById(R.id.btnVolver);
        // Inicializamos Retrofit
        productoApi = RetrofitClient.getClient().create(ProductoApi.class);


        btnVolver.setOnClickListener(v -> finish());

        btnCrearProducto.setOnClickListener(v -> crearProducto());
    }

    private void crearProducto() {
        String nombre = etNombre.getText().toString().trim();
        String precioStr = etPrecio.getText().toString().trim();

        if(nombre.isEmpty() || precioStr.isEmpty()){
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(precioStr);
        } catch (NumberFormatException e){
            Toast.makeText(this, "Precio inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        ProductoDTO productoDTO = new ProductoDTO(nombre, precio);

        Call<ProductoDTO> call = productoApi.crearProducto(productoDTO);
        call.enqueue(new Callback<ProductoDTO>() {
            @Override
            public void onResponse(Call<ProductoDTO> call, Response<ProductoDTO> response) {
                if(response.isSuccessful()){
                    Toast.makeText(CrearProductoActivity.this, "Producto creado", Toast.LENGTH_SHORT).show();
                    etNombre.setText("");
                    etPrecio.setText("");
                } else {
                    Toast.makeText(CrearProductoActivity.this, "Error al crear producto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ProductoDTO> call, Throwable t) {
                Toast.makeText(CrearProductoActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
