package com.inventory.smart.model;

public class Producto {
    private Long id;
    private String nombre;
    private String description; // mapeado como descripcion en los dtos
    private double precio;
    private int stock;
    private Categoria categoria;

    public Producto() {
    }

    public Producto(Long id, String nombre, String description, double precio, int stock, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.description = description;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return description;
    }

    public void setDescripcion(String description) {
        this.description = description;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    // Métodos atómicos para el control de concurrencia
    public int incrementarStock(int cantidad) {
        this.stock += cantidad;
        return this.stock;
    }

    public int decrementarStock(int cantidad) {
        this.stock -= cantidad;
        return this.stock;
    }
}
