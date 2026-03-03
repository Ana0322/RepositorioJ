import java.util.Scanner;
import java.util.InputMismatchException;

public class Escuela7 {

    static class Estudiante {
        String nombre;
        double calificacion;

        public Estudiante(String nombre, double calificacion) {
            this.nombre = nombre;
            this.calificacion = calificacion;
        }
    }

    public static void mostrarGrupo(Estudiante[] grupo, String letra) {
        System.out.println("Grupo " + letra + ":");
        for (int i = 0; i < grupo.length; i++) {
            if (grupo[i] != null) {
                System.out.println("Nombre: " + grupo[i].nombre +
                        " | Calificacion: " + grupo[i].calificacion);
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            Estudiante[][] estudiantes = new Estudiante[2][3];

            try {

                // Ingreso de estudiantes
                for (int i = 0; i < estudiantes.length; i++) {
                    for (int j = 0; j < estudiantes[i].length; j++) {

                        System.out.println("Estudiante posicion [" + i + "][" + j + "]");

                        String nombre = "";
                        while (true) {
                            System.out.print("Nombre: ");
                            nombre = sc.nextLine();
                            if (!nombre.trim().isEmpty()) break;
                            System.out.println("Error: nombre vacio.");
                        }

                        double calificacion = 0;
                        while (true) {
                            try {
                                System.out.print("Calificacion (0-100): ");
                                calificacion = sc.nextDouble();

                                if (calificacion < 0 || calificacion > 100) {
                                    throw new IllegalArgumentException("Calificacion fuera de rango.");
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
                        estudiantes[i][j] = new Estudiante(nombre, calificacion);
                        System.out.println();
                    }
                }

                // Crear arreglos para cada grupo (maximo 6 por simplicidad)
                Estudiante[] grupoA = new Estudiante[6];
                Estudiante[] grupoB = new Estudiante[6];
                Estudiante[] grupoC = new Estudiante[6];
                Estudiante[] grupoD = new Estudiante[6];
                Estudiante[] grupoF = new Estudiante[6];

                int a = 0, b = 0, c = 0, d = 0, f = 0;

                // Clasificar
                for (int i = 0; i < estudiantes.length; i++) {
                    for (int j = 0; j < estudiantes[i].length; j++) {

                        double nota = estudiantes[i][j].calificacion;

                        if (nota >= 90) {
                            grupoA[a++] = estudiantes[i][j];
                        } else if (nota >= 80) {
                            grupoB[b++] = estudiantes[i][j];
                        } else if (nota >= 70) {
                            grupoC[c++] = estudiantes[i][j];
                        } else if (nota >= 60) {
                            grupoD[d++] = estudiantes[i][j];
                        } else {
                            grupoF[f++] = estudiantes[i][j];
                        }
                    }
                }

                // Mostrar resultados
                mostrarGrupo(grupoA, "A");
                mostrarGrupo(grupoB, "B");
                mostrarGrupo(grupoC, "C");
                mostrarGrupo(grupoD, "D");
                mostrarGrupo(grupoF, "F");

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