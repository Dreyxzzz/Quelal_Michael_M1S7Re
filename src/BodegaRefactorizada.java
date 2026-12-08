import java.util.Scanner;

public class BodegaRefactorizada {
    public static final int CAPACIDAD = 10;
    public static final int STOCK_BAJO = 5;
    public static final int SALIR = 5;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] codigos = new String[CAPACIDAD];
        String[] nombres = new String[CAPACIDAD];
        int[] cantidades = new int[CAPACIDAD];

        codigos[0] = "P01"; nombres[0] = "Arroz"; cantidades[0] = 20;
        codigos[1] = "P02"; nombres[1] = "Aceite"; cantidades[1] = 4;
        int total = 2;

        int opcion = 0;
        while (opcion != SALIR) {
            mostrarMenu();
            opcion = leerEntero(sc, "Opcion: ");

            switch (opcion) {
                case 1:
                    listar(codigos, nombres, cantidades, total);
                    break;
                case 2:
                    total = ingresar(sc, codigos, nombres, cantidades, total);
                    break;
                case 3:
                    despachar(sc, codigos, cantidades, total);
                    break;
                case 4:
                    alertas(nombres, cantidades, total);
                    break;
                case SALIR:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
            }
        }
    }

    public static void mostrarMenu() {
        System.out.println("\n1. Listar 2. Ingresar 3. Despachar 4. Alertas 5. Salir");
    }

    // IA: validacion de entrada entera con hasNextInt y limpieza de buffer
    public static int leerEntero(Scanner sc, String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese numero valido: ");
            sc.next();
        }
        int num = sc.nextInt();
        sc.nextLine();
        return num;
    }

    public static void listar(String[] codigos, String[] nombres, int[] cantidades, int total) {
        for (int i = 0; i < total; i++) {
            System.out.println(codigos[i] + " - " + nombres[i] + ": " + cantidades[i]);
        }
    }

    public static int ingresar(Scanner sc, String[] codigos, String[] nombres, int[] cantidades, int total) {
        if (total >= CAPACIDAD) {
            System.out.println("Bodega llena");
            return total;
        }
        System.out.print("Codigo: ");
        String cod = sc.nextLine();
        System.out.print("Nombre: ");
        String nom = sc.nextLine();
        int cant = leerEntero(sc, "Cantidad: ");

        if (cant > 0) {
            codigos[total] = cod;
            nombres[total] = nom;
            cantidades[total] = cant;
            System.out.println("Producto ingresado");
            return total + 1;
        }
        System.out.println("Cantidad invalida");
        return total;
    }

    // IA: busqueda por codigo en arreglos paralelos y descuento de stock
    public static void despachar(Scanner sc, String[] codigos, int[] cantidades, int total) {
        System.out.print("Codigo a despachar: ");
        String cod = sc.nextLine();
        int pos = -1;
        for (int i = 0; i < total; i++) {
            if (codigos[i].equals(cod)) {
                pos = i;
            }
        }
        if (pos == -1) {
            System.out.println("Producto no encontrado");
            return;
        }
        int monto = leerEntero(sc, "Monto: ");
        if (monto > 0 && monto <= cantidades[pos]) {
            cantidades[pos] -= monto;
            System.out.println("Despacho exitoso");
        } else {
            System.out.println("Stock insuficiente o monto invalido");
        }
    }

    public static void alertas(String[] nombres, int[] cantidades, int total) {
        for (int i = 0; i < total; i++) {
            if (cantidades[i] <= STOCK_BAJO) {
                System.out.println("ALERTA STOCK BAJO: " + nombres[i] + " (" + cantidades[i] + ")");
            }
        }
    }
}