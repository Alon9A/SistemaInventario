import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // POLIMORFISMO: Creamos una lista que almacena la referencia abstracta 'Producto',
        // pero instanciamos objetos concretos de sus diferentes subclases.
        List<Producto> inventario = new ArrayList<>();

        inventario.add(new Electronico("E101", "Laptop Gamer", 15000.00, 24));
        inventario.add(new Alimento("A201", "Leche Entera 1L", 28.00, 2)); // Próximo a caducar
        inventario.add(new Ropa("R301", "Chamarra de Mezclilla", 850.00, "L"));

        System.out.println("=== ESTADO INICIAL DEL INVENTARIO ===");
        mantenimientoEInventario(inventario);

        // Demostración de comportamiento dinámico (Aplicando 10% de descuento a todos)
        System.out.println("\n--- Aplicando 10% de descuento general a la base ---");
        for (Producto p : inventario) {
            p.aplicarDescuento(10);
        }

        System.out.println("\n=== INVENTARIO TRAS APLICAR DESCUENTO ===");
        mantenimientoEInventario(inventario);
    }

    // Método que demuestra el Polimorfismo: Procesa cualquier objeto derivado de Producto
    // invocando sus métodos sobrescritos sin importar la clase concreta.
    public static void mantenimientoEInventario(List<Producto> productos) {
        double valorTotalInventario = 0;

        for (Producto prod : productos) {
            // Invocación polimórfica del método mostrarDetalle() y calcularPrecioFinal()
            prod.mostrarDetalle();
            valorTotalInventario += prod.calcularPrecioFinal();
        }

        System.out.printf("%nValor total del inventario en piso: $%.2f%n", valorTotalInventario);
    }
}
// Proyecto completado