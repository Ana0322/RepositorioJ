import java.util.Scanner;
import java.util.InputMismatchException;

public class ProductosOferta10 {

    static class Producto {
        String nombre;
        double precio;
        boolean enOferta;

        public Producto(String nombre, double precio, boolean enOferta) {
            this.nombre = nombre;
            this.precio = precio;
            this.enOferta = enOferta;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            try {

                int n = 0;

                // Ingreso tamaño matriz
                while (true) {
                    try {
                        System.out.print("Ingrese tamaño de la matriz cuadrada: ");
                        n = sc.nextInt();

                        if (n <= 0)
                            throw new IllegalArgumentException("El tamaño debe ser mayor a 0.");

                        break;

                    } catch (InputMismatchException e) {
                        System.out.println("Error: ingrese numero entero valido.");
                        sc.next();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }

                sc.nextLine();

                Producto[][] matriz = new Producto[n][n];
                int contadorOferta = 0;

                // Ingreso de productos
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {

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

                                if (precio < 0)
                                    throw new IllegalArgumentException("Precio negativo no permitido.");

                                break;

                            } catch (InputMismatchException e) {
                                System.out.println("Error: ingrese numero valido.");
                                sc.next();
                            } catch (IllegalArgumentException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }

                        boolean enOferta = false;
                        while (true) {
                            try {
                                System.out.print("Esta en oferta? (true/false): ");
                                enOferta = sc.nextBoolean();
                                break;

                            } catch (InputMismatchException e) {
                                System.out.println("Error: ingrese true o false.");
                                sc.next();
                            }
                        }

                        sc.nextLine();

                        matriz[i][j] = new Producto(nombre, precio, enOferta);

                        if (enOferta) {
                            contadorOferta++;
                        }

                        System.out.println();
                    }
                }

                System.out.println("Total de productos en oferta: " + contadorOferta);

            } catch (Exception e) {
                System.out.println("Error general del sistema.");
            }

            while (true) {
                try {
                    System.out.println();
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