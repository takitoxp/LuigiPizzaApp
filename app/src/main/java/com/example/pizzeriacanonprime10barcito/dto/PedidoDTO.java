package com.example.pizzeriacanonprime10barcito.dto;

public class PedidoDTO {
    private Long id;
    private String cliente;
    private String direccionEntrega;
    private Double total;
    private String estado;

    public PedidoDTO() {}

    public PedidoDTO(String cliente, String direccionEntrega, Double total, String estado) {
        this.cliente = cliente;
        this.direccionEntrega = direccionEntrega;
        this.total = total;
        this.estado = estado;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getDireccionEntrega() { return direccionEntrega; }
    public void setDireccionEntrega(String direccionEntrega) { this.direccionEntrega = direccionEntrega; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
