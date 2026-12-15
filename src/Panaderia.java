// Clase hija 2 que hereda de ProductoSupermercado
public class Panaderia extends ProductoSupermercado {

    private boolean horneadoHoy;

    public Panaderia(String nombre, String departamento, double precio, boolean horneadoHoy) {
        super(nombre, departamento, precio);
        this.horneadoHoy = horneadoHoy;
        this.pasilloPrimitivo = 2;
        this.pasilloObjeto = 2;
        etiquetasPromocion.add("Fresco del día");
    }

    // Getter y Setter
    public boolean isHorneadoHoy() {
        return horneadoHoy;
    }
    public void setHorneadoHoy(boolean horneadoHoy) {
        this.horneadoHoy = horneadoHoy;
    }

    // Reinterpretación del metodo procesarEnCaja() de la clase padre
    @Override
    public void procesarEnCaja() {
        disponiblePrimitivo = false;
        disponibleObjeto = false;
        System.out.println("[Panaderia] " + nombrePublico + " ($" + getPrecioUnitarioPrivado()
                + ") pesado y embolsado; horneado hoy: " + horneadoHoy + ".");

    }
}
