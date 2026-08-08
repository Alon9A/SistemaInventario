// Hereda de Producto. Maneja días antes de la fecha de caducidad.
public class Alimento extends Producto {
    private int diasParaCaducar;

    public Alimento(String id, String nombre, double precioBase, int diasParaCaducar) {
        super(id, nombre, precioBase);
        this.diasParaCaducar = diasParaCaducar;
    }

    @Override
    public double calcularPrecioFinal() {
        // Si está próximo a caducar (3 días o menos), se aplica automáticamente un 20% de rebaja extra
        if (diasParaCaducar <= 3) {
            return precioBase * 0.80;
        }
        return precioBase;
    }

    @Override
    public void mostrarDetalle() {
        System.out.printf("[Alimento] ID: %s | Nombre: %s | Días p/Caducar: %d | Precio Final: $%.2f%n",
                id, nombre, diasParaCaducar, calcularPrecioFinal());
    }
}