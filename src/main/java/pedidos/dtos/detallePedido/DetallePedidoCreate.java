package pedidos.dtos.detallePedido;

import lombok.Data;

@Data
public class DetallePedidoCreate {
    private int cantidad;
    private Long productoId; 
}