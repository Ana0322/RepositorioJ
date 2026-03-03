import java.util.Scanner;
import java.util.InputMismatchException;

public class Teatro4 {

    static class Asiento {
        int numero;
        int fila;
        double precio;

        public Asiento(int numero, int fila, double precio) {
            this.numero = numero;
            this.fila = fila;
            this.precio = precio;
        }
    }

    // Verificar si el numero ya existe en la misma fila
    public static boolean numeroRepetido(Asiento[][] matriz, int fila, int numero) {
        for (int j = 0; j < matriz[fila].length; j++) {
            if (matriz[fila][j] != null && matriz[fila][j].numero == numero) {
                return true;
            }
        }
        return false;
    }

    // Ordenar cada fila por precio ascendente (burbuja)
    public static void ordenarPorPrecio(Asiento[][] matriz) {
        try {
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length - 1; j++) {
                    for (int k = 0; k < matriz[i].length - 1 - j; k++) {

                        if (matriz[i][k].precio > matriz[i][k + 1].precio) {

                            Asiento temp = matriz[i][k];
                            matriz[i][k] = matriz[i][k + 1];
                            matriz[i][k + 1] = temp;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al ordenar.");
        }
    }

    public static void mostrarMatriz(Asiento[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.println("Fila " + i + ":");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Asiento numero: " + matriz[i][j].numero +
                        " | Precio: " + matriz[i][j].precio);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            Asiento[][] teatro = new Asiento[2][5];

            try {

                for (int i = 0; i < teatro.length; i++) {
                    for (int j = 0; j < teatro[i].length; j++) {

                        System.out.println("Ingrese datos para fila " + i + " asiento " + j);

                        int numero = 0;

                        while (true) {
                            try {
                                System.out.print("Numero de asiento: ");
                                numero = sc.nextInt();

                                if (numeroRepetido(teatro, i, numero)) {
                                    throw new IllegalArgumentException("Numero de asiento repetido en la misma fila.");
                                }

                                break;

                            } catch (InputMismatchException e) {
                                System.out.println("Error: ingrese numero valido.");
                                sc.next();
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

                        sc.nextLine();

                        teatro[i][j] = new Asiento(numero, i, precio);
                        System.out.println();
                    }
                }

                System.out.println("Antes de ordenar:");
                mostrarMatriz(teatro);

                ordenarPorPrecio(teatro);

                System.out.println("Despues de ordenar por precio ascendente:");
                mostrarMatriz(teatro);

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