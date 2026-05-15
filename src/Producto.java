public class Producto {

    private String nombre;
    private double costo;
    private int cantidad;
    private String fechaIngreso;

    public Producto(String nombre, double costo, int cantidad, String fechaIngreso) {
        this.nombre = nombre;
        this.costo = costo;
        this.cantidad = cantidad;
        this.fechaIngreso = fechaIngreso;
    }

    public double calcularCostoTotal() {
        return costo * cantidad;
    }

    public void mostrarProducto() {

        System.out.println("Producto: " + nombre);
        System.out.println("Costo unitario: $" + costo);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Fecha de ingreso: " + fechaIngreso);
        System.out.println("Costo total: $" + calcularCostoTotal());
        System.out.println("----------------------------");
    }

    public int getCantidad() {
        return cantidad;
    }
}