package pedidos.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import pedidos.dtos.categoria.CategoriaCreate;
import pedidos.dtos.detallePedido.DetallePedidoDto;
import pedidos.dtos.pedido.PedidoDto;
import pedidos.dtos.producto.ProductoCreate;
import pedidos.dtos.producto.ProductoDto;
import pedidos.dtos.usuario.UsuarioCreate;
import pedidos.enums.Estado;
import pedidos.enums.FormaPago;
import pedidos.enums.Rol;

import java.time.LocalDate;
import java.util.ArrayList;
import lombok.RequiredArgsConstructor;
import pedidos.repositories.UsuarioRepository;

@Component
@RequiredArgsConstructor
public class CargaDatosIniciales implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;

    public CargaDatosIniciales() {
        this.usuarioRepository = null;
    }
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("==== INICIANDO INSTANCIACIÓN DE DTOs ====");

        // a) 2 Usuarios
        UsuarioCreate nicolas = new UsuarioCreate();
        nicolas.setNombre("Nicolás");
        nicolas.setApellido("Pannunzio");
        nicolas.setRol(Rol.ADMIN);

        UsuarioCreate margarita = new UsuarioCreate();
        margarita.setNombre("Margarita");
        margarita.setRol(Rol.USUARIO);

        // c) 3 Categorías
        CategoriaCreate catAlimentos = new CategoriaCreate();
        catAlimentos.setNombre("Alimentos Saludables");

        CategoriaCreate catSuplementos = new CategoriaCreate();
        catSuplementos.setNombre("Suplementos Deportivos");

        CategoriaCreate catIndumentaria = new CategoriaCreate();
        catIndumentaria.setNombre("Indumentaria Deportiva");

        // d) 10 Productos
        ProductoCreate p1 = new ProductoCreate(); p1.setNombre("Yogur Griego Casero"); p1.setPrecio(2500.0);
        ProductoCreate p2 = new ProductoCreate(); p2.setNombre("Ricota Entera"); p2.setPrecio(1500.0);
        ProductoCreate p3 = new ProductoCreate(); p3.setNombre("Proteína de Arveja"); p3.setPrecio(32000.0);
        ProductoCreate p4 = new ProductoCreate(); p4.setNombre("Frutos Secos Activados"); p4.setPrecio(5000.0);
        ProductoCreate p5 = new ProductoCreate(); p5.setNombre("Porción Carne Magra 120g"); p5.setPrecio(2000.0);
        ProductoCreate p6 = new ProductoCreate(); p6.setNombre("Creatina"); p6.setPrecio(15500.0);
        ProductoCreate p7 = new ProductoCreate(); p7.setNombre("Electrolitos"); p7.setPrecio(8500.0);
        ProductoCreate p8 = new ProductoCreate(); p8.setNombre("Zapatillas Running"); p8.setPrecio(85000.0);
        ProductoCreate p9 = new ProductoCreate(); p9.setNombre("Remera Entrenamiento"); p9.setPrecio(25000.0);
        ProductoCreate p10 = new ProductoCreate(); p10.setNombre("Short con Calza"); p10.setPrecio(22000.0);

        // Transformamos un par a DTO para poder meterlos en el detalle del pedido
        ProductoDto prodDto1 = new ProductoDto(); prodDto1.setNombre(p1.getNombre()); prodDto1.setPrecio(p1.getPrecio());
        ProductoDto prodDto5 = new ProductoDto(); prodDto5.setNombre(p5.getNombre()); prodDto5.setPrecio(p5.getPrecio());
        ProductoDto prodDto8 = new ProductoDto(); prodDto8.setNombre(p8.getNombre()); prodDto8.setPrecio(p8.getPrecio());
        ProductoDto prodDto9 = new ProductoDto(); prodDto9.setNombre(p9.getNombre()); prodDto9.setPrecio(p9.getPrecio());

        // b) 3 Pedidos con al menos 2 detalles cada uno
        // Pedido 1
        PedidoDto pedido1 = new PedidoDto();
        pedido1.setFecha(LocalDate.now());
        pedido1.setEstado(Estado.CONFIRMADO);
        pedido1.setFormaPago(FormaPago.TRANSFERENCIA);
        pedido1.setDetalles(new ArrayList<>());
        
        DetallePedidoDto det1_1 = new DetallePedidoDto(); det1_1.setProducto(prodDto1); det1_1.setCantidad(2);
        DetallePedidoDto det1_2 = new DetallePedidoDto(); det1_2.setProducto(prodDto9); det1_2.setCantidad(1);
        pedido1.getDetalles().add(det1_1);
        pedido1.getDetalles().add(det1_2);

        // Pedido 2
        PedidoDto pedido2 = new PedidoDto();
        pedido2.setEstado(Estado.PENDIENTE);
        pedido2.setFormaPago(FormaPago.EFECTIVO);
        pedido2.setDetalles(new ArrayList<>());
        
        DetallePedidoDto det2_1 = new DetallePedidoDto(); det2_1.setProducto(prodDto5); det2_1.setCantidad(3);
        DetallePedidoDto det2_2 = new DetallePedidoDto(); det2_2.setProducto(prodDto8); det2_2.setCantidad(1);
        pedido2.getDetalles().add(det2_1);
        pedido2.getDetalles().add(det2_2);

        // Pedido 3
        PedidoDto pedido3 = new PedidoDto();
        pedido3.setEstado(Estado.TERMINADO);
        pedido3.setFormaPago(FormaPago.TARJETA);
        pedido3.setDetalles(new ArrayList<>());
        
        DetallePedidoDto det3_1 = new DetallePedidoDto(); det3_1.setProducto(prodDto1); det3_1.setCantidad(5);
        DetallePedidoDto det3_2 = new DetallePedidoDto(); det3_2.setProducto(prodDto9); det3_2.setCantidad(2);
        pedido3.getDetalles().add(det3_1);
        pedido3.getDetalles().add(det3_2);

        System.out.println("==== DTOs INSTANCIADOS CON ÉXITO ====");
        System.out.println("Inyección por constructor funcionando: " + (usuarioRepository != null));
    }
}