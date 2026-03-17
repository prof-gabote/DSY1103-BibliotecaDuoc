package cl.duoc.biblioteca.controlador;

import cl.duoc.biblioteca.modelo.Libro;
import cl.duoc.biblioteca.servicio.LibroServicio;
import lombok.AllArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/libros")
@AllArgsConstructor
public class LibroControlador {

    private LibroServicio libroServicio;

    @GetMapping
    public List<Libro> obtenerTodosLosLibros() {
        return libroServicio.obtenerTodosLosLibros();
    }

    @PostMapping
    public Libro guardarLibro(@RequestBody Libro libro) {
        return libroServicio.guardarLibro(libro);
    }

    @DeleteMapping("/{id}")
    public void eliminarLibro(@PathVariable int id) {
        libroServicio.eliminarLibro(id);
    }

    @GetMapping("/{id}")
    public Libro obtenerLibroPorId(@PathVariable int id) {
        return libroServicio.obtenerLibroPorId(id);
    }

    @GetMapping("/isbn/{isbn}")
    public Libro obtenerLibroPorIsbn(@PathVariable String isbn) {
        return libroServicio.obtenerLibroPorIsbn(isbn);
    }

    @GetMapping("/titulo/{titulo}")
    public List<Libro> buscarLibrosPorTitulo(@PathVariable String titulo) {
        return libroServicio.buscarLibrosPorTitulo(titulo);
    }

    @GetMapping("/autor/{autor}")
    public List<Libro> buscarLibrosPorAutor(@PathVariable String autor) {
        return libroServicio.buscarLibrosPorAutor(autor);
    }

    @GetMapping("/fechaPublicacion/{fechaPublicacion}")
    public List<Libro> buscarLibrosPorFechaPublicacion(@PathVariable LocalDate fechaPublicacion) {
        return libroServicio.buscarLibrosPorFechaPublicacion(fechaPublicacion);
    }

    @GetMapping("/editorial/{editorial}")
    public List<Libro> buscarLibrosPorEditorial(@PathVariable String editorial) {
        return libroServicio.buscarLibrosPorEditorial(editorial);
    }

    @PutMapping
    public Libro actualizarLibro(@RequestBody Libro libro) {
        return libroServicio.actualizarLibro(libro);
    }
}
