import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AVL arbol = new AVL();
        int opcion;

        do {
            System.out.println("\n===== MENU ARBOL AVL =====");
            System.out.println("1. Insertar llave");
            System.out.println("2. Buscar llave");
            System.out.println("3. Eliminar llave");
            System.out.println("4. Mostrar árbol en orden (in-order)");
            System.out.println("5. Mostrar árbol como pirámide");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Opción inválida. Intente de nuevo: ");
                scanner.next();
            }
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la llave a insertar: ");
                    int llaveInsertar = scanner.nextInt();
                    arbol.insertar(llaveInsertar);
                    System.out.println("Llave insertada correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese la llave a buscar: ");
                    int llaveBuscar = scanner.nextInt();
                    NodoAVL encontrado = arbol.buscar(llaveBuscar);
                    if (encontrado != null) {
                        System.out.println("La llave " + llaveBuscar + " SÍ se encuentra en el árbol.");
                    } else {
                        System.out.println("La llave " + llaveBuscar + " NO se encuentra en el árbol.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese la llave a eliminar: ");
                    int llaveEliminar = scanner.nextInt();
                    arbol.eliminar(llaveEliminar);
                    System.out.println("Operación de eliminación realizada (si existía la llave).");
                    break;

                case 4:
                    System.out.println("Contenido del árbol en orden (in-order):");
                    arbol.imprimirEnOrden();
                    break;

                case 5:
                    System.out.println("Visualización del árbol en forma de pirámide:\n");
                    arbol.imprimirArbolPiramide();
                    break;

                case 6:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 6);

        scanner.close();
    }
}

