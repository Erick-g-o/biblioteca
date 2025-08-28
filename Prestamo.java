import java.time.LocalDate;
public class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaInicio;
    private LocalDate fechaLimite;
    public Prestamo(Libro libro, Usuario usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaInicio = LocalDate.now();
        this.fechaLimite = fechaInicio.plusDays(7);
    }
    public Libro getLibro() {
        return libro;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public LocalDate getFechaLimite() {
        return fechaLimite;
    }
    public void mostrarPrestamo() {
        System.out.println("Libro: " + libro.getTitulo() + " | Usuario: " + usuario.getIdUsuario() +
                " | Fecha inicio: " + fechaInicio + " | Fecha límite: " + fechaLimite);
    }
}
