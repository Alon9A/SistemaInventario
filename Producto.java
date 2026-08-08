// Clase abstracta base que define los atributos comunes y el contrato de métodos abstractos.
public abstract class Producto implements Descontable {
    protected String id;
    protected String nombre;
    protected double precioBase;

    public Producto(String id, String nombre, double precioBase) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    // Método abstracto: Cada subclase calcula impuestos o recargos según su categoría.
    public abstract double calcularPrecioFinal();

    // Método abstracto: Cada subclase muestra su propia información técnica/específica.
    public abstract void mostrarDetalle();

    // Implementación general del descuento proveniente de la interfaz Descontable
    @Override
    public void aplicarDescuento(double porcentaje) {
        this.precioBase -= this.precioBase * (porcentaje / 100.0);
    }

    // Getters
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
}