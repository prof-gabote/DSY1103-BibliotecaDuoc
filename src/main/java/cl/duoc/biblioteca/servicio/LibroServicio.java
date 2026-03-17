package cl.duoc.biblioteca.servicio;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import cl.duoc.biblioteca.modelo.Libro;
import cl.duoc.biblioteca.repositorio.LibroRepositorio;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LibroServicio {

    private LibroRepositorio libroRepositorio;

    public List<Libro> obtenerTodosLosLibros() {
        return libroRepositorio.findAll();
    }

    public Libro guardarLibro(Libro libro) {
        return libroRepositorio.save(libro);
    }

    public void eliminarLibro(int id) {
        libroRepositorio.deleteById(id);
    }

    public Libro obtenerLibroPorId(int id) {
        return libroRepositorio.findById(id);
    }

    public Libro obtenerLibroPorIsbn(String isbn) {
        return libroRepositorio.findByIsbn(isbn);
    }

    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        return libroRepositorio.findByTituloContainingIgnoreCase(titulo);
    }

    public List<Libro> buscarLibrosPorAutor(String autor) {
        return libroRepositorio.findByAutorContainingIgnoreCase(autor);
    }

    public List<Libro> buscarLibrosPorFechaPublicacion(LocalDate fechaPublicacion) {
        return libroRepositorio.findByFechaPublicacion(fechaPublicacion);
    }

    public List<Libro> buscarLibrosPorEditorial(String editorial) {
        return libroRepositorio.findByEditorialContainingIgnoreCase(editorial);
    }

    public Libro actualizarLibro(Libro libro) {
        return libroRepositorio.update(libro);
    }

}
