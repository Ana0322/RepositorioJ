import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Arrays;

public class Almacennuevo8 {

    static class Producto {
        String nombre;
        double peso;
        String categoria;

        public Producto(String nombre, double peso, String categoria) {
            this.nombre = nombre;
            this.peso = peso;
            this.categoria = categoria;
        }
    }

    public static void mostrarMatriz(Producto[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.println("Seccion " + i + ":");
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] != null) {
                    System.out.println("Nombre: " + matriz[i][j].nombre +
                            " | Peso: " + matriz[i][j].peso +
                            " | Categoria: " + matriz[i][j].categoria);
                }
            }
            System.out.println();
        }
    }

    // Metodo para mostrar lista ordenada por peso
    public static void mostrarListaOrdenada(Producto[] lista, int total) {

        Arrays.sort(lista, 0, total, (p1, p2) -> Double.compare(p1.peso, p2.peso));

        System.out.println("=== LISTA COMPLETA ORDENADA POR PESO ===");

        for (int i = 0; i < total; i++) {
            System.out.println("Nombre: " + lista[i].nombre +
                    " | Peso: " + lista[i].peso +
                    " | Categoria: " + lista[i].categoria);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            Producto[] alimentos = new Producto[10];
            Producto[] bebidas = new Producto[10];
            Producto[] limpieza = new Producto[10];
            Producto[] otros = new Producto[10];

            Producto[] todos = new Producto[40]; // Para ordenar al final
            int totalProductos = 0;

            int a = 0, b = 0, l = 0, o = 0;

            try {

                for (int i = 0; i < 10; i++) {

                    System.out.println("Producto " + (i + 1));

                    String nombre = "";
                    while (true) {
                        System.out.print("Nombre: ");
                        nombre = sc.nextLine();
                        if (!nombre.trim().isEmpty()) break;
                        System.out.println("Error: nombre vacio.");
                    }

                    double peso = 0;
                    while (true) {
                        try {
                            System.out.print("Peso en kilos (ejemplo 2.4): ");
                            String entrada = sc.nextLine();

                            peso = Double.parseDouble(entrada);

                            if (peso <= 0) {
                                throw new IllegalArgumentException("El peso debe ser mayor a 0.");
                            }

                            break;

                        } catch (NumberFormatException e) {
                            System.out.println("Error: ingrese un numero decimal valido.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }

                    String categoria = "";
                    while (true) {
                        System.out.print("Categoria (Alimentos/Bebidas/Limpieza/Otros): ");
                        categoria = sc.nextLine();

                        if (categoria.equalsIgnoreCase("Alimentos") ||
                            categoria.equalsIgnoreCase("Bebidas") ||
                            categoria.equalsIgnoreCase("Limpieza") ||
                            categoria.equalsIgnoreCase("Otros")) {
                            break;
                        } else {
                            System.out.println("Error: categoria invalida.");
                        }
                    }

                    Producto p = new Producto(nombre, peso, categoria);

                    // Guardar en lista general
                    todos[totalProductos++] = p;

                    if (categoria.equalsIgnoreCase("Alimentos")) {
                        alimentos[a++] = p;
                    } else if (categoria.equalsIgnoreCase("Bebidas")) {
                        bebidas[b++] = p;
                    } else if (categoria.equalsIgnoreCase("Limpieza")) {
                        limpieza[l++] = p;
                    } else {
                        otros[o++] = p;
                    }

                    System.out.println();
                }

                // Crear matriz estanteria 4x5
                Producto[][] estanteria = new Producto[4][5];

                for (int i = 0; i < a && i < 5; i++)
                    estanteria[0][i] = alimentos[i];

                for (int i = 0; i < b && i < 5; i++)
                    estanteria[1][i] = bebidas[i];

                for (int i = 0; i < l && i < 5; i++)
                    estanteria[2][i] = limpieza[i];

                for (int i = 0; i < o && i < 5; i++)
                    estanteria[3][i] = otros[i];

                System.out.println("=== Estanterias organizadas ===");
                mostrarMatriz(estanteria);

                // Mostrar lista ordenada al final
                mostrarListaOrdenada(todos, totalProductos);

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