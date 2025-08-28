import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n=====  Menú Biblioteca  =====");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Mostrar libros disponibles");
            System.out.println("6. Mostrar usuarios");
            System.out.println("7. Mostrar historial de préstamos");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();
                    System.out.print("Código: ");
                    String codigo = sc.nextLine();
                    biblioteca.registrarLibro(titulo, autor, codigo);
                    break;
                case 2:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("ID Usuario: ");
                    String idUsuario = sc.nextLine();
                    biblioteca.registrarUsuario(nombre, idUsuario);
                    break;
                case 3:
                    System.out.print("ID Usuario: ");
                    String idU = sc.nextLine();
                    System.out.print("Código libro: ");
                    String codL = sc.nextLine();
                    biblioteca.prestarLibro(idU, codL);
                    break;
                case 4:
                    System.out.print("ID Usuario: ");
                    String idUD = sc.nextLine();
                    System.out.print("Código libro: ");
                    String codLD = sc.nextLine();
                    biblioteca.devolverLibro(idUD, codLD);
                    break;
                case 5:
                    biblioteca.mostrarLibrosDisponibles();
                    break;
                case 6:
                    biblioteca.mostrarUsuarios();
                    break;
                case 7:
                    biblioteca.mostrarHistorialPrestamos();
                    break;
                case 0:
                    System.out.println(" Saliendo del sistema...");
                    break;
                default:
                    System.out.println(" Opción inválida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}
