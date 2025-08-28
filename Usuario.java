import java.util.ArrayList;
public class Usuario {
    private String nombre;
    private String idUsuario;
    private ArrayList<Libro> librosPrestados;
    public Usuario(String nombre, String idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
        this.librosPrestados = new ArrayList<>();
    }
    public void mostrarDatos() {
        System.out.println("Usuario: " + nombre + " | ID: " + idUsuario);
        System.out.println("Libros prestados:");
        for (Libro l : librosPrestados) {
            System.out.println(" - " + l.getTitulo());
        }
    }
    public boolean agregarPrestamo(Libro libro) {
        if (librosPrestados.size() >= 3) {
            System.out.println("El usuario ya tiene 3 libros prestados.");
            return false;
        }
        librosPrestados.add(libro);
        return true;
    }
    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
    }
    public String getIdUsuario() {
        return idUsuario;
    }
}
 

