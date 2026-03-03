import java.util.Scanner;
import java.util.InputMismatchException;

public class InventarioTotal2 {

    static class Producto {
        String nombre;
        double precio;
        int cantidad;

        public Producto(String nombre, double precio, int cantidad) {
            this.nombre = nombre;
            this.precio = precio;
            this.cantidad = cantidad;
        }
    }

    public static int calcularInventarioTotal(Producto[][] matriz) {

        int suma = 0;

        try {
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {

                    if (matriz[i][j] != null) {
                        suma += matriz[i][j].cantidad;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al calcular inventario.");
        }

        return suma;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            Producto[][] tienda = new Producto[2][5]; // 10 productos

            try {

                for (int i = 0; i < tienda.length; i++) {
                    for (int j = 0; j < tienda[i].length; j++) {

                        System.out.println("Ingrese datos para la posicion [" + i + "][" + j + "]");

                        String nombre = "";
                        while (true) {
                            try {
                                System.out.print("Nombre: ");
                                nombre = sc.nextLine();

                                if (nombre.trim().isEmpty()) {
                                    throw new IllegalArgumentException("Nombre vacio.");
                                }
                                break;

                            } catch (IllegalArgumentException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }

                        double precio = 0;
                        while (true) {
                            try {
                                System.out.print("Precio: ");
                                precio = sc.nextDouble();

                                if (precio < 0) {
                                    throw new IllegalArgumentException("Precio negativo.");
                                }
                                break;

                            } catch (InputMismatchException e) {
                                System.out.println("Error: ingrese numero valido.");
                                sc.next();
                            } catch (IllegalArgumentException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }

                        int cantidad = 0;
                        while (true) {
                            try {
                                System.out.print("Cantidad: ");
                                cantidad = sc.nextInt();

                                if (cantidad < 0) {
                                    throw new IllegalArgumentException("Cantidad negativa.");
                                }
                                break;

                            } catch (InputMismatchException e) {
                                System.out.println("Error: ingrese entero valido.");
                                sc.next();
                            } catch (IllegalArgumentException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }

                        sc.nextLine(); // limpiar buffer
                        tienda[i][j] = new Producto(nombre, precio, cantidad);
                        System.out.println();
                    }
                }

                int total = calcularInventarioTotal(tienda);
                System.out.println("Inventario total de la tienda: " + total);

            } catch (Exception e) {
                System.out.println("Error general del sistema.");
            }

            // Menu repetir o finalizar
            while (true) {
                try {
                    System.out.println("Desea repetir el programa?");
                    System.out.println("1. Si");
                    System.out.println("2. No");

                    int opcion = sc.nextInt();
                    sc.nextLine(); // limpiar buffer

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
                    System.out.println("Error: ingrese un numero valido.");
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