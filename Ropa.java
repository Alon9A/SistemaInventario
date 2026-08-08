// Hereda de Producto. Maneja el atributo de talla.
public class Ropa extends Producto {
    private String talla;

    public Ropa(String id, String nombre, double precioBase, String talla) {
        super(id, nombre, precioBase);
        this.talla = talla;
    }

    @Override
    public double calcularPrecioFinal() {
        // La ropa no lleva recargos especiales en este modelo
        return precioBase;
    }

    @Override
    public void mostrarDetalle() {
        System.out.printf("[Ropa] ID: %s | Nombre: %s | Talla: %s | Precio Final: $%.2f%n",
                id, nombre, talla, calcularPrecioFinal());
    }
}