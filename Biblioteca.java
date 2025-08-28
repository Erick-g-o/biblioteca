import java.util.ArrayList;
import java.util.Iterator;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Biblioteca {
    private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Prestamo> prestamos;
    public Biblioteca() {
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
        prestamos = new ArrayList<>();
    }
    public void registrarLibro(String titulo, String autor, String codigo) {
        libros.add(new Libro(titulo, autor, codigo));
        System.out.println(" Libro registrado correctamente.");
    }
    public void registrarUsuario(String nombre, String idUsuario) {
        usuarios.add(new Usuario(nombre, idUsuario));
        System.out.println(" Usuario registrado correctamente.");
    }
    public void mostrarLibrosDisponibles() {
        System.out.println("\n Libros disponibles:");
        for (Libro l : libros) {
            if (l.isDisponible()) l.mostrarDatos();
        }
    }
    public void mostrarUsuarios() {
        System.out.println("\n Lista de usuarios:");
        for (Usuario u : usuarios) {
            u.mostrarDatos();
        }
    }
    public void prestarLibro(String idUsuario, String codigoLibro) {
        Usuario usuario = buscarUsuario(idUsuario);
        Libro libro = buscarLibro(codigoLibro);
        if (usuario == null || libro == null) {
            System.out.println(" Usuario o libro no encontrado.");
            return;
        }
        if (!libro.isDisponible()) {
            System.out.println(" El libro ya está prestado.");
            return;
        }
        if (usuario.agregarPrestamo(libro)) {
            libro.marcarPrestado();
            Prestamo prestamo = new Prestamo(libro, usuario);
            prestamos.add(prestamo);
            System.out.println(" Préstamo realizado correctamente.");
        }
    }
    public void devolverLibro(String idUsuario, String codigoLibro) {
        Iterator<Prestamo> it = prestamos.iterator();
        while (it.hasNext()) {
            Prestamo p = it.next();
            if (p.getUsuario().getIdUsuario().equals(idUsuario) &&
                p.getLibro().getCodigo().equals(codigoLibro)) {
                Libro libro = p.getLibro();
                libro.marcarDisponible();
                p.getUsuario().devolverLibro(libro);
                long diasRetraso = ChronoUnit.DAYS.between(p.getFechaLimite(), LocalDate.now());
                if (diasRetraso > 0) {
                    long multa = diasRetraso * 500;
                    System.out.println(" El libro tiene " + diasRetraso + " días de retraso. Multa: $" + multa);
                } else {
                    System.out.println(" Libro devuelto sin multa.");
                }
                it.remove();
                return;
            }
        }
        System.out.println(" No se encontró el préstamo.");
    }
    public void mostrarHistorialPrestamos() {
        System.out.println("\n Historial de préstamos:");
        for (Prestamo p : prestamos) {
            p.mostrarPrestamo();
        }
    }
    private Usuario buscarUsuario(String idUsuario) {
        for (Usuario u : usuarios) {
            if (u.getIdUsuario().equals(idUsuario)) return u;
        }
        return null;
    }
    private Libro buscarLibro(String codigo) {
        for (Libro l : libros) {
            if (l.getCodigo().equals(codigo)) return l;
        }
        return null;
    }
}
