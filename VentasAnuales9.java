import java.util.Scanner;
import java.util.InputMismatchException;

public class VentasAnuales9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            String[] nombres = new String[5];
            double[][] ventas = new double[5][12];
            double[] totalPorVendedor = new double[5];

            try {

                // Ingreso de nombres
                for (int i = 0; i < 5; i++) {
                    while (true) {
                        System.out.print("Nombre del vendedor " + (i + 1) + ": ");
                        nombres[i] = sc.nextLine();
                        if (!nombres[i].trim().isEmpty()) break;
                        System.out.println("Error: nombre vacio.");
                    }
                }

                System.out.println();

                // Ingreso de ventas
                for (int i = 0; i < 5; i++) {

                    System.out.println("Ventas de " + nombres[i]);

                    for (int j = 0; j < 12; j++) {

                        while (true) {
                            try {
                                System.out.print("Mes " + (j + 1) + ": ");
                                ventas[i][j] = sc.nextDouble();

                                if (ventas[i][j] < 0)
                                    throw new IllegalArgumentException("Venta negativa no permitida.");

                                break;

                            } catch (InputMismatchException e) {
                                System.out.println("Error: ingrese numero valido.");
                                sc.next();
                            } catch (IllegalArgumentException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }

                        totalPorVendedor[i] += ventas[i][j];
                    }

                    System.out.println();
                }

                sc.nextLine();

                // Buscar mayor
                double mayorVenta = totalPorVendedor[0];
                String mejorVendedor = nombres[0];

                for (int i = 1; i < 5; i++) {
                    if (totalPorVendedor[i] > mayorVenta) {
                        mayorVenta = totalPorVendedor[i];
                        mejorVendedor = nombres[i];
                    }
                }

                // Mostrar totales
                System.out.println("=== Total anual por vendedor ===");
                for (int i = 0; i < 5; i++) {
                    System.out.println(nombres[i] + " vendio: " + totalPorVendedor[i]);
                }

                System.out.println();
                System.out.println("=== Mejor vendedor del año ===");
                System.out.println("Nombre: " + mejorVendedor);
                System.out.println("Venta total: " + mayorVenta);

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