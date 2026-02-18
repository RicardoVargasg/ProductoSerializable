import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionTienda {
    public static void main(String[] args) {
        String archivo = "inventario.dat";
        double precioMinimo = 50.0;

        List<Producto> almacen = new ArrayList<>();
        almacen.add(new Producto("Teclado", 50, 10));
        almacen.add(new Producto("Nintendo Switch 2", 499.00, 5));
        almacen.add(new Producto("Ratón", 15.50, 20));
        almacen.add(new Producto("Television", 350.00, 3));
        almacen.add(new Producto("Alfombrilla", 12.00, 50));

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(almacen);
            System.out.println("Inventario guardado con éxito.");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }

        System.out.println("\nProductos con precio mayor a " + precioMinimo + "€:");

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            List<Producto> productosRecuperados = (List<Producto>) ois.readObject();

            for (Producto p : productosRecuperados) {
                if (p.getPrecio() > precioMinimo) {
                    System.out.println(p);
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}