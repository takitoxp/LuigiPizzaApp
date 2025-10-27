package com.example.pizzeriacanonprime10barcito.api;
import com.example.pizzeriacanonprime10barcito.dto.ProductoDTO;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ProductoApi {

    @POST("productos/crear")
    Call<ProductoDTO> crearProducto(@Body ProductoDTO producto);

    @GET("productos/listar")
    Call<List<ProductoDTO>> listarProductos();
}
