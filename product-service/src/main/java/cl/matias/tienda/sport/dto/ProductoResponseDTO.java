package cl.matias.tienda.sport.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductoResponseDTO {

    private Long id;
    private String nombre;
    private String marca;
    private String descripcion;
    private BigDecimal precio;
    private String talla;
    private Integer stock_ini;
}
