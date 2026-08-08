// Hereda de Producto (Herencia). Representa tecnología con impuestos específicos y garantía.
public class Electronico extends Producto {
    private int mesesGarantia;

    public Electronico(String id, String nombre, double precioBase, int mesesGarantia) {
        super(id, nombre, precioBase);
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public double calcularPrecioFinal() {
        // Los electrónicos incluyen un 16% de IVA sobre el precio base
        return precioBase * 1.16;
    }

    @Override
    public void mostrarDetalle() {
        System.out.printf("[Electrónico] ID: %s | Nombre: %s | Garantía: %d meses | Precio Final (c/IVA): $%.2f%n",
                id, nombre, mesesGarantia, calcularPrecioFinal());
    }
}