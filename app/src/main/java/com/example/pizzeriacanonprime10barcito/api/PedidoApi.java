package com.example.pizzeriacanonprime10barcito.api;

import com.example.pizzeriacanonprime10barcito.dto.PedidoDTO;
import com.example.pizzeriacanonprime10barcito.model.Pedido;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface PedidoApi {

    @POST("pedidos/crear")
    Call<PedidoDTO> crearPedido(@Body PedidoDTO pedido);

    @GET("pedidos/listar")
    Call<List<PedidoDTO>> listarPedidos();

    @PUT("pedidos/estado/{id}")
    Call<Pedido> actualizarEstado(@Path("id") Long id, @Query("estado") String estado);
    @DELETE("pedidos/eliminar/{id}")
    Call<Void> eliminarPedido(@Path("id") Long id);
}

