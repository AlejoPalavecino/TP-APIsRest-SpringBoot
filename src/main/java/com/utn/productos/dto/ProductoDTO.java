package com.utn.productos.dto;

import com.utn.productos.model.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(name = "ProductoDTO", description = "Payload para crear o actualizar un producto")
public class ProductoDTO {

    @NotBlank
    @Size(min = 3, max = 100)
    @Schema(description = "Nombre del producto", example = "Auriculares Bluetooth")
    private String nombre;

    @Size(max = 500)
    @Schema(description = "Descripción opcional del producto", example = "Modelo inalámbrico con cancelación de ruido")
    private String descripcion;

    @NotNull
    @DecimalMin(value = "0.01")
    @Schema(description = "Precio en moneda local", example = "15000.0")
    private Double precio;

    @NotNull
    @Min(0)
    @Schema(description = "Stock disponible en unidades", example = "25")
    private Integer stock;

    @NotNull
    @Schema(description = "Categoría a la que pertenece", implementation = Categoria.class, example = "ELECTRONICA")
    private Categoria categoria;

    public ProductoDTO() {
    }

    public ProductoDTO(
            String nombre,
            String descripcion,
            Double precio,
            Integer stock,
            Categoria categoria) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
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
