package com.backend.tienda_mudra.config;

import com.backend.tienda_mudra.model.Categoria;
import com.backend.tienda_mudra.model.Producto;
import com.backend.tienda_mudra.model.Usuario;
import com.backend.tienda_mudra.repository.CategoriaRepository;
import com.backend.tienda_mudra.repository.ProductoRepository;
import com.backend.tienda_mudra.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepo;
    private final CategoriaRepository categoriaRepo;
    private final ProductoRepository productoRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        cargarUsuariosIniciales();
        cargarCategorias();
        cargarProductos();
    }

    private void cargarUsuariosIniciales() {
        // 1. Perfil Administrador (Dueño)
        if (!usuarioRepo.existsByCorreoIgnoreCase("admin@duoc.cl")) {
            usuarioRepo.save(Usuario.builder()
                    .run("11111111-1")
                    .nombre("Administrador")
                    .apellidos("Tienda Mudra")
                    .correo("admin@duoc.cl")
                    .fechaNacimiento("1995-05-15")
                    .rol("Administrador")
                    .region("Metropolitana de Santiago")
                    .comuna("Santiago")
                    .direccion("Av. Vicuña Mackenna 4917")
                    .contrasena(passwordEncoder.encode("Admin1234"))
                    .build());
            System.out.println(">>> Perfil Administrador creado: admin@duoc.cl / Admin1234");
        }

        // 2. Perfil Vendedor (Gestión de productos)
        if (!usuarioRepo.existsByCorreoIgnoreCase("vendedor@duoc.cl")) {
            usuarioRepo.save(Usuario.builder()
                    .run("22222222-2")
                    .nombre("Vendedor")
                    .apellidos("Tienda Mudra")
                    .correo("vendedor@duoc.cl")
                    .fechaNacimiento("1998-08-20")
                    .rol("Vendedor")
                    .region("Metropolitana de Santiago")
                    .comuna("Providencia")
                    .direccion("Av. Providencia 1234")
                    .contrasena(passwordEncoder.encode("Vendedor12"))
                    .build());
            System.out.println(">>> Perfil Vendedor creado: vendedor@duoc.cl / Vendedor12");
        }

        // 3. Perfil Cliente de demostración (Adicional al registro público)
        if (!usuarioRepo.existsByCorreoIgnoreCase("cliente@duoc.cl")) {
            usuarioRepo.save(Usuario.builder()
                    .run("33333333-3")
                    .nombre("Cliente")
                    .apellidos("Prueba Duoc")
                    .correo("cliente@duoc.cl")
                    .fechaNacimiento("2000-03-10")
                    .rol("Cliente")
                    .region("Metropolitana de Santiago")
                    .comuna("La Florida")
                    .direccion("Av. La Florida 5678")
                    .contrasena(passwordEncoder.encode("Cliente123"))
                    .build());
            System.out.println(">>> Perfil Cliente creado: cliente@duoc.cl / Cliente123");
        }
    }

    private void cargarCategorias() {
        if (categoriaRepo.count() == 0) {
            List<Categoria> categorias = List.of(
                    new Categoria("polerones", "Polerones"),
                    new Categoria("poleras", "Poleras"),
                    new Categoria("pantalones", "Pantalones"),
                    new Categoria("chaquetas", "Chaquetas"),
                    new Categoria("accesorios", "Accesorios")
            );
            categoriaRepo.saveAll(categorias);
            System.out.println(">>> 5 Categorías cargadas correctamente.");
        }
    }

    private void cargarProductos() {
        if (productoRepo.count() == 0) {
            List<Producto> productos = List.of(
                    // POLERONES (4)
                    Producto.builder()
                            .id("PROD-001")
                            .nombre("Polerón Oversize Mudra Essential Negro")
                            .precio(34990)
                            .precioOferta(29990)
                            .stock(25)
                            .stockCritico(5)
                            .descripcion("Polerón canguro corte oversize de algodón franela pesado, ideal para uso diario urbano.")
                            .material("100% Algodón Franela 380g")
                            .img("https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=600")
                            .categoria("polerones")
                            .build(),
                    Producto.builder()
                            .id("PROD-002")
                            .nombre("Polerón Hoodie Street Gris Melange")
                            .precio(32990)
                            .precioOferta(null)
                            .stock(18)
                            .stockCritico(4)
                            .descripcion("Polerón con capucha forrada, cordones planos y estampado minimalista en pecho.")
                            .material("80% Algodón, 20% Poliéster")
                            .img("https://images.unsplash.com/photo-1578768079052-aa76e52ff62e?w=600")
                            .categoria("polerones")
                            .build(),
                    Producto.builder()
                            .id("PROD-003")
                            .nombre("Polerón Crewneck Vintage Arena")
                            .precio(29990)
                            .precioOferta(24990)
                            .stock(15)
                            .stockCritico(3)
                            .descripcion("Polerón cuello redondo lavado vintage en tono arena con puños acanalados.")
                            .material("100% Algodón Orgánico")
                            .img("https://images.unsplash.com/photo-1620799140408-edc6dcb6d633?w=600")
                            .categoria("polerones")
                            .build(),
                    Producto.builder()
                            .id("PROD-004")
                            .nombre("Polerón Zip-Up Técnico Verde Oliva")
                            .precio(39990)
                            .precioOferta(null)
                            .stock(12)
                            .stockCritico(3)
                            .descripcion("Polerón con cierre completo metálico, bolsillos laterales ocultos y calce relajado.")
                            .material("Algodón French Terry")
                            .img("https://images.unsplash.com/photo-1509942774463-acf339cf87d5?w=600")
                            .categoria("polerones")
                            .build(),

                    // POLERAS (4)
                    Producto.builder()
                            .id("PROD-005")
                            .nombre("Polera Boxy Fit Blanca Heavyweight")
                            .precio(16990)
                            .precioOferta(13990)
                            .stock(40)
                            .stockCritico(8)
                            .descripcion("Polera de gramaje alto con cuello grueso acanalado y caída estructurada.")
                            .material("100% Algodón Peinado 260g")
                            .img("https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=600")
                            .categoria("poleras")
                            .build(),
                    Producto.builder()
                            .id("PROD-006")
                            .nombre("Polera Gráfica Mudra Studio Negra")
                            .precio(18990)
                            .precioOferta(null)
                            .stock(30)
                            .stockCritico(6)
                            .descripcion("Polera urbana con serigrafía de alta densidad en espalda y detalle frontal.")
                            .material("100% Algodón")
                            .img("https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?w=600")
                            .categoria("poleras")
                            .build(),
                    Producto.builder()
                            .id("PROD-007")
                            .nombre("Polera Manga Larga Striped Retro")
                            .precio(21990)
                            .precioOferta(17990)
                            .stock(20)
                            .stockCritico(5)
                            .descripcion("Polera manga larga a rayas teñidas en hilo con estética skate noventera.")
                            .material("100% Algodón Jersey")
                            .img("https://images.unsplash.com/photo-1618354691373-d851c5c3a990?w=600")
                            .categoria("poleras")
                            .build(),
                    Producto.builder()
                            .id("PROD-008")
                            .nombre("Polera Washed Charcoal Acid")
                            .precio(19990)
                            .precioOferta(null)
                            .stock(22)
                            .stockCritico(5)
                            .descripcion("Polera con proceso acid wash gris carbón, cada prenda tiene un acabado único.")
                            .material("100% Algodón")
                            .img("https://images.unsplash.com/photo-1503341504253-dff4815485f1?w=600")
                            .categoria("poleras")
                            .build(),

                    // PANTALONES (4)
                    Producto.builder()
                            .id("PROD-009")
                            .nombre("Pantalón Cargo Parachute Negro")
                            .precio(38990)
                            .precioOferta(32990)
                            .stock(16)
                            .stockCritico(4)
                            .descripcion("Pantalón cargo amplio con 6 bolsillos funcionales y ajustadores en basta.")
                            .material("Ripstop Algodón / Poliamida")
                            .img("https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?w=600")
                            .categoria("pantalones")
                            .build(),
                    Producto.builder()
                            .id("PROD-010")
                            .nombre("Jeans Baggy Carpenter Azul Medio")
                            .precio(42990)
                            .precioOferta(null)
                            .stock(14)
                            .stockCritico(3)
                            .descripcion("Denim rígido de 14 oz con costuras reforzadas y presilla lateral estilo carpintero.")
                            .material("100% Denim Algodón")
                            .img("https://images.unsplash.com/photo-1542272604-787c3835535d?w=600")
                            .categoria("pantalones")
                            .build(),
                    Producto.builder()
                            .id("PROD-011")
                            .nombre("Pantalón Chino Relaxed Beige")
                            .precio(34990)
                            .precioOferta(27990)
                            .stock(19)
                            .stockCritico(4)
                            .descripcion("Pantalón de gabardina suave con pinzas frontales y corte recto contemporáneo.")
                            .material("98% Algodón, 2% Elastano")
                            .img("https://images.unsplash.com/photo-1473966968600-fa801b869a1a?w=600")
                            .categoria("pantalones")
                            .build(),
                    Producto.builder()
                            .id("PROD-012")
                            .nombre("Jogger Fleece Urbano Gris Oscuro")
                            .precio(28990)
                            .precioOferta(null)
                            .stock(24)
                            .stockCritico(5)
                            .descripcion("Pantalón de buzo premium con pretina elástica, cordón interior y puños ajustados.")
                            .material("85% Algodón, 15% Poliéster")
                            .img("https://images.unsplash.com/photo-1552902865-b72c031ac5ea?w=600")
                            .categoria("pantalones")
                            .build(),

                    // CHAQUETAS (4)
                    Producto.builder()
                            .id("PROD-013")
                            .nombre("Chaqueta Cortavientos Anorak Negra")
                            .precio(49990)
                            .precioOferta(41990)
                            .stock(10)
                            .stockCritico(2)
                            .descripcion("Cortavientos repelente al agua con medio cierre, bolsillo canguro y capucha ajustable.")
                            .material("100% Nylon Taslan")
                            .img("https://images.unsplash.com/photo-1591047139829-d91aecb6caea?w=600")
                            .categoria("chaquetas")
                            .build(),
                    Producto.builder()
                            .id("PROD-014")
                            .nombre("Chaqueta Denim Trucker Negra Lavada")
                            .precio(54990)
                            .precioOferta(null)
                            .stock(11)
                            .stockCritico(3)
                            .descripcion("Chaqueta clásica de mezclilla negra desgastada con botones metálicos grabados.")
                            .material("100% Denim Algodón")
                            .img("https://images.unsplash.com/photo-1576871337622-98d48d1cf531?w=600")
                            .categoria("chaquetas")
                            .build(),
                    Producto.builder()
                            .id("PROD-015")
                            .nombre("Chaqueta Bomber Varsity Verde Bosque")
                            .precio(59990)
                            .precioOferta(49990)
                            .stock(8)
                            .stockCritico(2)
                            .descripcion("Chaqueta universitaria con cuello rib rayado, forro acolchado y broches frontales.")
                            .material("Paño de Lana / Poliuretano")
                            .img("https://images.unsplash.com/photo-1551028719-00167b16eac5?w=600")
                            .categoria("chaquetas")
                            .build(),
                    Producto.builder()
                            .id("PROD-016")
                            .nombre("Sobrecamisa Franela Cuadros Café")
                            .precio(36990)
                            .precioOferta(null)
                            .stock(15)
                            .stockCritico(3)
                            .descripcion("Sobrecamisa gruesa ideal para media estación con bolsillos de solapa en el pecho.")
                            .material("100% Algodón Cepillado")
                            .img("https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=600")
                            .categoria("chaquetas")
                            .build(),

                    // ACCESORIOS (4)
                    Producto.builder()
                            .id("PROD-017")
                            .nombre("Gorro Beanie Tejido Mudra Negro")
                            .precio(11990)
                            .precioOferta(8990)
                            .stock(35)
                            .stockCritico(7)
                            .descripcion("Gorro tejido acanalado con etiqueta bordada de alta definición en el doblez.")
                            .material("100% Acrílico Suave")
                            .img("https://images.unsplash.com/photo-1576871337632-b9aef4c17ab9?w=600")
                            .categoria("accesorios")
                            .build(),
                    Producto.builder()
                            .id("PROD-018")
                            .nombre("Jockey Dad Hat Bordado Beige")
                            .precio(14990)
                            .precioOferta(null)
                            .stock(28)
                            .stockCritico(6)
                            .descripcion("Gorra de 6 paneles con visera curva, hebilla metálica ajustable y logo bordado.")
                            .material("100% Sarga de Algodón")
                            .img("https://images.unsplash.com/photo-1588850561407-ed78c282e89b?w=600")
                            .categoria("accesorios")
                            .build(),
                    Producto.builder()
                            .id("PROD-019")
                            .nombre("Bolso Crossbody Urbano Negro")
                            .precio(22990)
                            .precioOferta(18990)
                            .stock(20)
                            .stockCritico(4)
                            .descripcion("Bandolera compacta resistente al agua con correa regulable y cierres sellados.")
                            .material("Poliéster Cordura 600D")
                            .img("https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=600")
                            .categoria("accesorios")
                            .build(),
                    Producto.builder()
                            .id("PROD-020")
                            .nombre("Pack 3 Calcetines Deportivos Mudra")
                            .precio(9990)
                            .precioOferta(null)
                            .stock(50)
                            .stockCritico(10)
                            .descripcion("Pack de tres pares de calcetines media caña con planta acolchada y logo tejido.")
                            .material("80% Algodón, 17% Poliamida, 3% Elastano")
                            .img("https://images.unsplash.com/photo-1586350977771-b3b0abd50c82?w=600")
                            .categoria("accesorios")
                            .build()
            );
            productoRepo.saveAll(productos);
            System.out.println(">>> 20 Productos cargados correctamente en la base de datos.");
        }
    }
}
