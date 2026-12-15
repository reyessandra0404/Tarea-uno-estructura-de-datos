import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // --- POLIMORFISMO: tipo de referencia de clase padre con constructor de clases hijas ---
        ProductoSupermercado p1 = new Lacteo("Leche Entera", "Lácteos", 25.50, true);
        ProductoSupermercado p2 = new Panaderia("Bolillo Tradicional", "Panadería", 3.50, true);
        ProductoSupermercado p3 = new Bebida("Agua Mineral", "Bebidas", 15.00, 600);

        // Lista de tipo ProductoSupermercado para recorrer todos los objetos
        ArrayList<ProductoSupermercado> carrito = new ArrayList<>();
        carrito.add(p1);
        carrito.add(p2);
        carrito.add(p3);

        System.out.println("=== Ejecución polimórfica con ciclo for ===");
        // Ciclo for que ejecuta el método reinterpretado en cada objeto
        for (int i = 0; i < carrito.size(); i++) {
            carrito.get(i).procesarEnCaja();
        }

        // Uso de encapsulamiento (getter y setter), tipos intercalados y colecciones
        System.out.println("\n=== Encapsulamiento y colecciones ===");
        p1.setPrecioUnitarioPrivado(28.00);
        System.out.println("Nuevo precio de p1: $" + p1.getPrecioUnitarioPrivado());
        System.out.println("Edad primitiva vs objeto en p1: " + p1.codigoPrimitivo + " / " + p1.pasilloObjeto);
        System.out.println("Etiquetas en p2 (HashSet): " + p2.etiquetasPromocion);
        System.out.println("Datos en p3 (HashMap): " + p3.datosProveedor);
    }
}


