package com.utn.productos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(name = "ActualizarStockDTO", description = "Payload para actualizar únicamente el stock")
public class ActualizarStockDTO {

    @NotNull
    @Min(0)
    @Schema(description = "Nuevo valor del stock en unidades", example = "10")
    private Integer stock;

    public ActualizarStockDTO() {
    }

    public ActualizarStockDTO(Integer stock) {
        this.stock = stock;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
