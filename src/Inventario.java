import java.util.ArrayList;

public class Inventario {

    private ArrayList<Producto> listaProductos;

    public Inventario() {
        listaProductos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        listaProductos.add(p);
    }

    public void mostrarInventario() {

        if (listaProductos.isEmpty()) {
            System.out.println("No existen productos registrados.");
        } else {

            for (Producto p : listaProductos) {
                p.mostrarProducto();
            }
        }
    }

    public int calcularEspacioUsado() {

        int total = 0;

        for (Producto p : listaProductos) {
            total += p.getCantidad();
        }

        return total;
    }
}