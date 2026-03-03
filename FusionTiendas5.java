import java.util.Scanner;
import java.util.InputMismatchException;

public class FusionTiendas5 {

    static class Producto {
        String nombre;
        double precio;
        int stock;

        public Producto(String nombre, double precio, int stock) {
            this.nombre = nombre;
            this.precio = precio;
            this.stock = stock;
        }
    }

    // Metodo para fusionar
    public static Producto[] fusionar(Producto[][] tienda1, Producto[][] tienda2) {

        Producto[] resultado = new Producto[tienda1.length * tienda1[0].length 
                                            + tienda2.length * tienda2[0].length];

        int indice = 0;

        try {
            // Agregar todos los productos de tienda1
            for (int i = 0; i < tienda1.length; i++) {
                for (int j = 0; j < tienda1[i].length; j++) {
                    resultado[indice++] = tienda1[i][j];
                }
            }

            // Comparar productos de tienda2
            for (int i = 0; i < tienda2.length; i++) {
                for (int j = 0; j < tienda2[i].length; j++) {

                    Producto prod2 = tienda2[i][j];
                    boolean encontrado = false;

                    for (int k = 0; k < indice; k++) {
                        if (resultado[k].nombre.equalsIgnoreCase(prod2.nombre)) {
                            resultado[k].stock += prod2.stock;
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        resultado[indice++] = prod2;
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error al fusionar las tiendas.");
        }

        return resultado;
    }

    public static void mostrarResultado(Producto[] productos) {
        System.out.println("Matriz fusionada:");
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] != null) {
                System.out.println("Nombre: " + productos[i].nombre +
                        " | Precio: " + productos[i].precio +
                        " | Stock total: " + productos[i].stock);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            Producto[][] tienda1 = new Producto[2][2];
            Producto[][] tienda2 = new Producto[2][2];

            try {

                System.out.println("=== INGRESAR DATOS TIENDA 1 ===");
                ingresarProductos(sc, tienda1);

                System.out.println("=== INGRESAR DATOS TIENDA 2 ===");
                ingresarProductos(sc, tienda2);

                Producto[] fusion = fusionar(tienda1, tienda2);

                mostrarResultado(fusion);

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

    // Metodo auxiliar para ingresar productos
    public static void ingresarProductos(Scanner sc, Producto[][] tienda) {

        for (int i = 0; i < tienda.length; i++) {
            for (int j = 0; j < tienda[i].length; j++) {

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

                int stock = 0;
                while (true) {
                    try {
                        System.out.print("Stock: ");
                        stock = sc.nextInt();
                        if (stock < 0) throw new IllegalArgumentException();
                        break;
                    } catch (Exception e) {
                        System.out.println("Error: stock invalido.");
                        sc.next();
                    }
                }

                sc.nextLine();
                tienda[i][j] = new Producto(nombre, precio, stock);
                System.out.println();
            }
        }
    }
} 