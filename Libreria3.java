import java.util.Scanner;
import java.util.InputMismatchException;

public class Libreria3 {

    static class Libro {
        String titulo;
        String autor;
        double precio;

        public Libro(String titulo, String autor, double precio) {
            this.titulo = titulo;
            this.autor = autor;
            this.precio = precio;
        }
    }

    public static Libro encontrarMasCaro(Libro[][] matriz) {

        Libro masCaro = null;

        try {
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {

                    if (matriz[i][j] != null) {

                        if (masCaro == null || matriz[i][j].precio > masCaro.precio) {
                            masCaro = matriz[i][j];
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al buscar el libro mas caro.");
        }

        return masCaro;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            Libro[][] libreria = new Libro[2][5]; // 10 libros

            try {

                for (int i = 0; i < libreria.length; i++) {
                    for (int j = 0; j < libreria[i].length; j++) {

                        System.out.println("Ingrese datos para la posicion [" + i + "][" + j + "]");

                        String titulo = "";
                        while (true) {
                            try {
                                System.out.print("Titulo: ");
                                titulo = sc.nextLine();

                                if (titulo.trim().isEmpty()) {
                                    throw new IllegalArgumentException("Titulo vacio.");
                                }
                                break;

                            } catch (IllegalArgumentException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }

                        String autor = "";
                        while (true) {
                            try {
                                System.out.print("Autor: ");
                                autor = sc.nextLine();

                                if (autor.trim().isEmpty()) {
                                    throw new IllegalArgumentException("Autor vacio.");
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

                        sc.nextLine(); // limpiar buffer

                        libreria[i][j] = new Libro(titulo, autor, precio);
                        System.out.println();
                    }
                }

                Libro masCaro = encontrarMasCaro(libreria);

                if (masCaro != null) {
                    System.out.println("El libro mas caro es:");
                    System.out.println("Titulo: " + masCaro.titulo);
                    System.out.println("Autor: " + masCaro.autor);
                    System.out.println("Precio: " + masCaro.precio);
                } else {
                    System.out.println("No hay libros en la matriz.");
                }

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