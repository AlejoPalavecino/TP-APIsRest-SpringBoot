package com.utn.productos.dto;

import com.utn.productos.model.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ProductoResponseDTO", description = "Representación de un producto devuelto por la API")
public class ProductoResponseDTO {

    @Schema(description = "Identificador único del producto", example = "1")
    private Long id;

    @Schema(description = "Nombre del producto", example = "Auriculares Bluetooth")
    private String nombre;

    @Schema(description = "Descripción del producto", example = "Modelo inalámbrico con cancelación de ruido")
    private String descripcion;

    @Schema(description = "Precio en moneda local", example = "15000.0")
    private Double precio;

    @Schema(description = "Stock disponible en unidades", example = "25")
    private Integer stock;

    @Schema(description = "Categoría a la que pertenece", implementation = Categoria.class, example = "ELECTRONICA")
    private Categoria categoria;

    public ProductoResponseDTO() {
    }

    public ProductoResponseDTO(
            Long id,
            String nombre,
            String descripcion,
            Double precio,
            Integer stock,
            Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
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
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
