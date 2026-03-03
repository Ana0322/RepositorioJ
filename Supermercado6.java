import java.util.Scanner;
import java.util.InputMismatchException;

public class Supermercado6 {

    static class Producto {
        String nombre;
        double precio;
        boolean disponibilidad;

        public Producto(String nombre, double precio, boolean disponibilidad) {
            this.nombre = nombre;
            this.precio = precio;
            this.disponibilidad = disponibilidad;
        }
    }

    // Metodo para filtrar productos disponibles
    public static Producto[][] filtrarDisponibles(Producto[][] matriz) {

        Producto[][] nueva = new Producto[matriz.length][matriz[0].length];

        try {
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {

                    if (matriz[i][j] != null && matriz[i][j].disponibilidad) {
                        nueva[i][j] = matriz[i][j];
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al filtrar productos.");
        }

        return nueva;
    }

    public static void mostrarMatriz(Producto[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                if (matriz[i][j] != null) {
                    System.out.println("Nombre: " + matriz[i][j].nombre +
                            " | Precio: " + matriz[i][j].precio +
                            " | Disponible: " + matriz[i][j].disponibilidad);
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            Producto[][] supermercado = new Producto[2][3];

            try {

                for (int i = 0; i < supermercado.length; i++) {
                    for (int j = 0; j < supermercado[i].length; j++) {

                        System.out.println("Producto posicion [" + i + "][" + j + "]");

                        String nombre = "";
                        while (true) {
                            System.out.print("Nombre: ");
                            nombre = sc.nextLine();
                            if (!nombre.trim().isEmpty()) break;
                            System.out.println("Error: nombre vacio.");
                        }

                        double precio = 0;
                        while (true) {
                            try {
                                System.out.print("Precio: ");
                                precio = sc.nextDouble();
                                if (precio < 0) throw new IllegalArgumentException();
                                break;
                            } catch (Exception e) {
                                System.out.println("Error: precio invalido.");
                                sc.next();
                            }
                        }

                        boolean disponibilidad = false;
                        while (true) {
                            try {
                                System.out.print("Disponible? (true/false): ");
                                disponibilidad = sc.nextBoolean();
                                break;
                            } catch (InputMismatchException e) {
                                System.out.println("Error: ingrese true o false.");
                                sc.next();
                            }
                        }

                        sc.nextLine();
                        supermercado[i][j] = new Producto(nombre, precio, disponibilidad);
                        System.out.println();
                    }
                }

                Producto[][] disponibles = filtrarDisponibles(supermercado);

                System.out.println("=== Productos disponibles ===");
                mostrarMatriz(disponibles);

            } catch (Exception e) {
                System.out.println("Error general del sistema.");
            }

            while (true) {
                try {
                    System.out.println("Desea repetir?");
                    System.out.println("1. Si");
                    System.out.println("2. No");

                    int opcion = sc.nextInt();
                    sc.nextLine();

                    if (opcion == 1) {
                        continuar = true;
                        break;
                    } else if (opcion == 2) {
                        continuar = false;
                        break;
                    } else {
                        throw new IllegalArgumentException("Opcion invalida.");
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Error: ingrese numero valido.");
                    sc.next();
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }

        sc.close();
        System.out.println("Programa finalizado.");
    }
}