package com.example.pizzeriacanonprime10barcito.dto;

public class ProductoDTO {
    private Long id;
    private String nombre;
    private Double precio;

    private boolean seleccionado = false; // <-- para marcar si el usuario lo eligió
    public ProductoDTO() {} // constructor vacío


    // Constructor, getters y setters
    public boolean isSeleccionado() { return seleccionado; }
    public void setSeleccionado(boolean seleccionado) { this.seleccionado = seleccionado; }
    public ProductoDTO(String nombre, Double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
}