import java.util.Scanner;

public class Sistema {

    private Scanner sc;
    private Inventario inventario;

    private double presupuestoMaximo = 5000;
    private double costoAcumulado = 0;

    private int espacioMaximo = 100;

    public Sistema() {

        sc = new Scanner(System.in);
        inventario = new Inventario();
    }

    public void ejecutarSistema() {

        int opcion;

        do {

            System.out.println("\n===== SISTEMA INVENTARIO =====");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Mostrar restricciones");
            System.out.println("4. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    registrarProducto();
                    break;

                case 2:
                    inventario.mostrarInventario();
                    break;

                case 3:
                    mostrarRestricciones();
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 4);
    }

    public void registrarProducto() {

        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.print("Costo unitario: ");
        double costo = sc.nextDouble();

        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        System.out.print("Fecha de ingreso: ");
        String fecha = sc.nextLine();

        double costoTotal = costo * cantidad;

        if ((costoAcumulado + costoTotal) > presupuestoMaximo) {

            System.out.println("ERROR: Presupuesto excedido.");

        } else if ((inventario.calcularEspacioUsado() + cantidad) > espacioMaximo) {

            System.out.println("ERROR: Espacio insuficiente.");

        } else {

            Producto p = new Producto(nombre, costo, cantidad, fecha);

            inventario.agregarProducto(p);

            costoAcumulado += costoTotal;

            System.out.println("Producto registrado correctamente.");
        }
    }

    public void mostrarRestricciones() {

        System.out.println("\n===== RESTRICCIONES =====");
        System.out.println("Presupuesto maximo: $" + presupuestoMaximo);
        System.out.println("Costo acumulado: $" + costoAcumulado);

        System.out.println("Espacio maximo: " + espacioMaximo);
        System.out.println("Espacio utilizado: " + inventario.calcularEspacioUsado());

        System.out.println("Control de fechas de ingreso de productos.");
    }
}