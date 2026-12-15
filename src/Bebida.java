// Clase hija 3 que hereda de ProductoSupermercado
public class Bebida extends ProductoSupermercado {

    private int mililitros;

    public Bebida(String nombre, String departamento, double precio, int mililitros) {
        super(nombre, departamento, precio);
        this.mililitros = mililitros;
        this.pasilloPrimitivo = 6;
        this.pasilloObjeto = 6;
        etiquetasPromocion.add("Bebidas");
    }

    //Getter y Setter
    public int getMililitros() {
        return mililitros;
    }

    public void setMililitros(int mililitros) {
        this.mililitros = mililitros;
    }

    // Reinterpretación del método procesarEnCaja() de la clase padre
    @Override
    public void procesarEnCaja() {
        disponiblePrimitivo = true;
        disponibleObjeto = true;
        System.out.println("[Bebida] " + nombrePublico + " de " + mililitros
                + " ml ($" + getPrecioUnitarioPrivado() + ") registrada en carrito.");
    }
}
