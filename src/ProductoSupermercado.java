import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

// Clase padre: las demás clases heredarán de ella usando "extends"
public class ProductoSupermercado {

    // --- ENCAPSULAMIENTO: atributos public, protected y private ---
    public String nombrePublico;             // Visible desde cualquier clase
    protected String departamentoProtegido;   // Visible en este paquete y en clases hijas
    private double precioUnitarioPrivado;     // Solo visible aquí (se usa getter y setter)

    // --- 8 TIPOS DE DATOS: primitivos y no primitivos (wrappers) intercalados ---
    // 1. byte / Byte
    public byte pasilloPrimitivo = 1;
    public Byte pasilloObjeto = 1;

    // 2. short / Short
    public short stockPrimitivo = 25;
    public Short stockObjeto = 25;

    // 3. int / Integer (ejemplo solicitado en la tarea)
    public int codigoPrimitivo = 100;          // Días de vigencia / edad de lote
    public Integer codigoObjeto = 100;

    // 4. long / Long
    public long codigoBarrasPrimitivo = 7501000001L;
    public Long codigoBarrasObjeto = 7501000001L;

    // 5. float / Float
    public float pesoPrimitivo = 1.5f;
    public Float pesoObjeto = 1.5f;

    // 6. double / Double
    public double descuentoPrimitivo = 15.50;
    public Double descuentoObjeto = 15.50;

    // 7. boolean / Boolean
    public boolean disponiblePrimitivo = true;
    public Boolean disponibleObjeto = true;

    // 8. char / Character
    public char categoriaPrimitivo = 'A' ;
    public Character categoriaObjeto = 'A' ;

    // --- ESTRUCTURAS DE DATOS SOLICITADAS ---
    protected ArrayList<String> sucursalesDisponibles = new ArrayList<>(); // Lista ordenada
    protected LinkedList<String> ordenReposicion = new LinkedList<>();      // Lista doblemente enlazada
    protected HashSet<String> etiquetasPromocion = new HashSet<>();         // Sin elementos duplicados
    protected HashMap<String, String> datosProveedor = new HashMap<>();      // Pares clave -> valor

    // Constructor de la clase padre
    public ProductoSupermercado(String nombrePublico, String departamentoProtegido, double precioUnitarioPrivado) {
        this.nombrePublico = nombrePublico;
        this.departamentoProtegido = departamentoProtegido;
        this.precioUnitarioPrivado = precioUnitarioPrivado;

        // Valores iniciales en las estructuras de datos
        sucursalesDisponibles.add("Sucursal Centro");
        ordenReposicion.add("Revisar anaquel matutino");
        etiquetasPromocion.add("Inventario activo");
        datosProveedor.put("Departamento", departamentoProtegido);
    }

    // Getter para obtener el precio privado
    public double getPrecioUnitarioPrivado() {
        return precioUnitarioPrivado;
    }

    // Setter para actualizar el precio privado validando que no sea negativo
    public void setPrecioUnitarioPrivado(double precioUnitarioPrivado) {
        if (precioUnitarioPrivado >= 0) {
            this.precioUnitarioPrivado = precioUnitarioPrivado;
        }
    }

    // Método que será reinterpretado (sobrescrito) por las clases hijas -> POLIMORFISMO
    public void procesarEnCaja() {
        System.out.println("Escaneando producto " + nombrePublico
                + " (" + departamentoProtegido + ") en caja.");
    }
}
