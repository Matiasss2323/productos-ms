package cl.matias.tienda.sport.controller;

import cl.matias.tienda.sport.dto.ProductoResponseDTO;
import cl.matias.tienda.sport.model.Producto;
import cl.matias.tienda.sport.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    // 1. Listar todos los productos
    @GetMapping
    public List<ProductoResponseDTO> listarProductos() {
        return productoService.obtenerTodos();
    }

    // 2. Obtener un producto por ID (Este lo usará OpenFeign más adelante)
    @GetMapping("/{id}")
    public ProductoResponseDTO obtenerProducto(@PathVariable Long id) {
        return productoService.obtenerPorId(id);
    }

    // 3. Guardar un nuevo producto
    // Usamos @Valid para que las anotaciones @NotBlank, @Min, etc., funcionen
    @PostMapping
    public ProductoResponseDTO guardarProducto(@RequestBody Producto producto) {
        try {
            return productoService.guardar(producto);
        } 
        catch (Exception e) {
            throw new RuntimeException("EL ERROR REAL ES: " + e.getMessage());
        }
    }

    // 4. Actualizar un producto existente
    @PutMapping("/{id}")
    public ProductoResponseDTO actualizarProducto(@PathVariable Long id, @Valid @RequestBody Producto producto) {
        return productoService.actualizar(id, producto);
    }

    // 5. Eliminar un producto
    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        productoService.eliminar(id);
    }
}