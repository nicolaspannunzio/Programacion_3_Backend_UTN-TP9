package pedidos.dtos.producto;

import lombok.Data;

@Data
public class ProductoEdit { 
    private String nombre;
    private Double precio;
    private String descripcion;
    private int stock;
    private String imagen;
    private Boolean disponible;
}