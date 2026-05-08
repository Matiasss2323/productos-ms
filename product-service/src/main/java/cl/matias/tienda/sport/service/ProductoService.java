package cl.matias.tienda.sport.service;

import cl.matias.tienda.sport.dto.ProductoResponseDTO;
import cl.matias.tienda.sport.model.Producto;
import cl.matias.tienda.sport.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    // 1. Obtener todos los productos mapeados a DTO
    public List<ProductoResponseDTO> obtenerTodos() {
        List<Producto> productos = productoRepository.findAll();
        // Al escribir el método mapearADto abajo, esta línea ya no dará error
        return productos.stream()
                .map(this::mapearADto)
                .collect(Collectors.toList());
    }

    // 2. Obtener por ID
    public ProductoResponseDTO obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con el ID: " + id));
        return mapearADto(producto);
    }

    // 3. Guardar producto
    public ProductoResponseDTO guardar(Producto producto) {
        Producto productoGuardado = productoRepository.save(producto);
        return mapearADto(productoGuardado);
    }

    // 4. Actualizar producto (Siguiendo tu estilo de PacienteService)
    public ProductoResponseDTO actualizar(Long id, Producto detallesProducto) {
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado para actualizar"));

        productoExistente.setNombre(detallesProducto.getNombre());
        productoExistente.setMarca(detallesProducto.getMarca());
        productoExistente.setDescripcion(detallesProducto.getDescripcion());
        productoExistente.setPrecio(detallesProducto.getPrecio());
        productoExistente.setTalla(detallesProducto.getTalla());
        productoExistente.setStock_ini(detallesProducto.getStock_ini());

        Producto productoActualizado = productoRepository.save(productoExistente);
        return mapearADto(productoActualizado);
    }

    // 5. Eliminar
    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el ID para eliminar"));
        productoRepository.delete(producto);
    }

    // --- EL MÉTODO QUE SOLUCIONA TU ERROR ---
    // Este debe ir al final, antes de cerrar la última llave de la clase
    private ProductoResponseDTO mapearADto(Producto producto) {
        ProductoResponseDTO dto = new ProductoResponseDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setMarca(producto.getMarca());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        dto.setTalla(producto.getTalla());
        dto.setStock_ini(producto.getStock_ini());
        return dto;
    }
}