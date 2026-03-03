import java.util.Scanner;
import java.util.InputMismatchException;

public class Almacen1 {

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

    public static void buscarProducto(Producto[][] matriz, String nombreBuscado) {

        if (nombreBuscado == null || nombreBuscado.trim().isEmpty()) {
            System.out.println("Error: nombre de busqueda invalido.");
            return;
        }

        boolean encontrado = false;

        try {
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {

                    if (matriz[i][j] != null &&
                        matriz[i][j].nombre.equalsIgnoreCase(nombreBuscado)) {

                        System.out.println("Producto encontrado en:");
                        System.out.println("Fila: " + i);
                        System.out.println("Columna: " + j);
                        System.out.println("Precio: " + matriz[i][j].precio);
                        System.out.println("Cantidad: " + matriz[i][j].cantidad);

                        encontrado = true;
                        return;
                    }
                }
            }

            if (!encontrado) {
                System.out.println("Producto no encontrado.");
            }

        } catch (NullPointerException e) {
            System.out.println("Error: existe una posicion vacia en la matriz.");
        } catch (Exception e) {
            System.out.println("Error inesperado en la busqueda.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Producto[][] almacen = new Producto[5][6];

        try {

            for (int i = 0; i < almacen.length; i++) {
                for (int j = 0; j < almacen[i].length; j++) {

                    System.out.println("Ingrese datos para la posicion [" + i + "][" + j + "]");

                    String nombre = "";

                    // Validar nombre
                    while (true) {
                        try {
                            System.out.print("Nombre: ");
                            nombre = sc.nextLine();

                            if (nombre.trim().isEmpty()) {
                                throw new IllegalArgumentException("El nombre no puede estar vacio.");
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
                                throw new IllegalArgumentException("El precio no puede ser negativo.");
                            }

                            break;

                        } catch (InputMismatchException e) {
                            System.out.println("Error: debe ingresar un numero valido.");
                            sc.next(); // limpiar entrada incorrecta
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
                                throw new IllegalArgumentException("La cantidad no puede ser negativa.");
                            }

                            break;

                        } catch (InputMismatchException e) {
                            System.out.println("Error: debe ingresar un numero entero valido.");
                            sc.next();
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }

                    sc.nextLine(); // limpiar buffer

                    almacen[i][j] = new Producto(nombre, precio, cantidad);
                    System.out.println();
                }
            }

            // Buscar producto
            System.out.print("Ingrese el nombre del producto a buscar: ");
            String nombreBuscado = sc.nextLine();

            buscarProducto(almacen, nombreBuscado);

        } catch (OutOfMemoryError e) {
            System.out.println("Error: memoria insuficiente.");
        } catch (Exception e) {
            System.out.println("Error general del sistema.");
        } finally {
            sc.close();
            System.out.println("Programa finalizado.");
        }
    }
}