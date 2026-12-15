// Clase hija 1 que hereda de ProductoSupermercado
public class Lacteo extends ProductoSupermercado {

    private boolean requiereRefrigeracion;

    public Lacteo(String nombre, String departamento, double precio, boolean requiereRefrigeracion) {
        // Llama al constructor de la clase padre
        super(nombre, departamento, precio);
        this.requiereRefrigeracion = requiereRefrigeracion;
        this.pasilloPrimitivo = 4;
        this.pasilloObjeto = 4;
        etiquetasPromocion.add("Cadena de frío");
    }

    //Getter y Setter
    public boolean isRequiereRefrigeracion() {
        return requiereRefrigeracion;
    }
public void setRequiereRefrigeracion(boolean requiereRefrigeracion) {
        this.requiereRefrigeracion = requiereRefrigeracion;
}

    // Reinterpretación del método procesarEnCaja() de la clase padre
    @Override
    public void procesarEnCaja() {
        disponiblePrimitivo = true;
        disponibleObjeto = true;
        System.out.println("[Lacteo] " + nombrePublico + " ($" + getPrecioUnitarioPrivado()
                + ") verificado en área de lácteos; refrigeración: " + requiereRefrigeracion + ".");
    }
}
