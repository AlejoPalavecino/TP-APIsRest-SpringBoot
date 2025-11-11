package com.utn.productos.controller;

import com.utn.productos.dto.ActualizarStockDTO;
import com.utn.productos.dto.ProductoDTO;
import com.utn.productos.dto.ProductoResponseDTO;
import com.utn.productos.exception.ErrorResponse;
import com.utn.productos.model.Categoria;
import com.utn.productos.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "Endpoints para gestionar productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    @Operation(summary = "Listar productos", description = "Obtiene todos los productos registrados")
    @io.swagger.v3.oas.annotations.responses.ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Listado obtenido correctamente",
                content = @Content(
                        mediaType = "application/json",
                        array = @ArraySchema(schema = @Schema(implementation = ProductoResponseDTO.class))))
    })
    public ResponseEntity<List<ProductoResponseDTO>> obtenerTodos() {
        List<ProductoResponseDTO> productos = productoService.obtenerTodos().stream()
                .map(productoService::toResponseDto)
                .toList();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto", description = "Retorna un producto por su identificador")
    @io.swagger.v3.oas.annotations.responses.ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Producto encontrado",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ProductoResponseDTO.class))),
        @ApiResponse(
                responseCode = "404",
                description = "Producto no encontrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<ProductoResponseDTO> obtenerPorId(
            @Parameter(description = "Identificador del producto", example = "1") @PathVariable Long id) {
        ProductoResponseDTO response = productoService.toResponseDto(productoService.obtenerPorIdOrThrow(id));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/categoria/{categoria}")
    @Operation(summary = "Filtrar por categoría", description = "Retorna todos los productos de una categoría")
    @io.swagger.v3.oas.annotations.responses.ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Productos filtrados correctamente",
                content = @Content(
                        mediaType = "application/json",
                        array = @ArraySchema(schema = @Schema(implementation = ProductoResponseDTO.class)))),
        @ApiResponse(
                responseCode = "400",
                description = "Categoría inválida",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<ProductoResponseDTO>> obtenerPorCategoria(
            @Parameter(description = "Categoría a consultar", example = "ELECTRONICA") @PathVariable Categoria categoria) {
        List<ProductoResponseDTO> productos = productoService.obtenerPorCategoria(categoria).stream()
                .map(productoService::toResponseDto)
                .toList();
        return ResponseEntity.ok(productos);
    }

    @PostMapping
    @Operation(summary = "Crear producto", description = "Registra un nuevo producto")
    @io.swagger.v3.oas.annotations.responses.ApiResponses({
        @ApiResponse(
                responseCode = "201",
                description = "Producto creado correctamente",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ProductoResponseDTO.class))),
        @ApiResponse(
                responseCode = "400",
                description = "Datos inválidos",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<ProductoResponseDTO> crearProducto(
            @Valid @RequestBody ProductoDTO productoDTO) {
        ProductoResponseDTO response = productoService.toResponseDto(
                productoService.crearProducto(productoService.fromDto(productoDTO)));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto", description = "Reemplaza por completo la información de un producto")
    @io.swagger.v3.oas.annotations.responses.ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Producto actualizado",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ProductoResponseDTO.class))),
        @ApiResponse(
                responseCode = "400",
                description = "Datos inválidos",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(
                responseCode = "404",
                description = "Producto no encontrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<ProductoResponseDTO> actualizarProducto(
            @Parameter(description = "Identificador del producto", example = "1") @PathVariable Long id,
            @Valid @RequestBody ProductoDTO productoDTO) {
        ProductoResponseDTO response = productoService.toResponseDto(
                productoService.actualizarProducto(id, productoService.fromDto(productoDTO)));
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/stock")
    @Operation(summary = "Actualizar stock", description = "Modifica únicamente el stock de un producto")
    @io.swagger.v3.oas.annotations.responses.ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Stock actualizado",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ProductoResponseDTO.class))),
        @ApiResponse(
                responseCode = "400",
                description = "Valor de stock inválido",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(
                responseCode = "404",
                description = "Producto no encontrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<ProductoResponseDTO> actualizarStock(
            @Parameter(description = "Identificador del producto", example = "1") @PathVariable Long id,
            @Valid @RequestBody ActualizarStockDTO actualizarStockDTO) {
        ProductoResponseDTO response =
                productoService.toResponseDto(productoService.actualizarStock(id, actualizarStockDTO.getStock()));
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto", description = "Elimina un producto existente")
    @io.swagger.v3.oas.annotations.responses.ApiResponses({
        @ApiResponse(responseCode = "204", description = "Producto eliminado"),
        @ApiResponse(
                responseCode = "404",
                description = "Producto no encontrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> eliminarProducto(
            @Parameter(description = "Identificador del producto", example = "1") @PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
