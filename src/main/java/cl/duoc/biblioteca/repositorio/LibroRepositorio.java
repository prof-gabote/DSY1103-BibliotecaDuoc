package cl.duoc.biblioteca.repositorio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import cl.duoc.biblioteca.modelo.Libro;

@Repository
public class LibroRepositorio {

    private List<Libro> listaLibros = new ArrayList<>();

    private LibroRepositorio() {
        listaLibros.add(new Libro(1, "El Quijote", "Miguel de Cervantes", "978-3-16-148410-0", LocalDate.of(1605, 1, 16), "Editorial A"));
        listaLibros.add(new Libro(2, "Cien Años de Soledad", "Gabriel García Márquez", "978-3-16-148410-1", LocalDate.of(1967, 5, 30), "Editorial B"));
        listaLibros.add(new Libro(3, "La Sombra del Viento", "Carlos Ruiz Zafón", "978-3-16-148410-2", LocalDate.of(2001, 4, 12), "Editorial C"));
        listaLibros.add(new Libro(4, "978-84-233-4233-5", "Rayuela", "Sudamericana", LocalDate.of(1963, 6, 28), "Julio Cortázar"));
        listaLibros.add(new Libro(5, "978-84-670-5974-2", "El amor en los tiempos del cólera", "Debolsillo", LocalDate.of(1985, 9, 5), "Gabriel García Márquez"));
    }

    public List<Libro> findAll() {
        return listaLibros;
    }

    public Libro findById(int id) {
        return listaLibros.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
    }

    public Libro findByIsbn(String isbn) {
        return listaLibros.stream().filter(x -> x.getIsbn() != null && isbn.equalsIgnoreCase(x.getIsbn())).findFirst()
                .orElse(null);
    }

    public List<Libro> findByTituloContainingIgnoreCase(String titulo) {
        return listaLibros.stream()
                .filter(x -> x.getTitulo() != null && x.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .toList();
    }

    public List<Libro> findByAutorContainingIgnoreCase(String autor) {
        return listaLibros.stream()
                .filter(x -> x.getAutor() != null && x.getAutor().toLowerCase().contains(autor.toLowerCase()))
                .toList();
    }

    public List<Libro> findByFechaPublicacion(LocalDate fechaPublicacion) {
        return listaLibros.stream()
                .filter(x -> x.getFechaPublicacion().equals(fechaPublicacion))
                .toList();
    }

    public List<Libro> findByEditorialContainingIgnoreCase(String editorial) {
        return listaLibros.stream()
                .filter(x -> x.getEditorial() != null
                        && x.getEditorial().toLowerCase().contains(editorial.toLowerCase()))
                .toList();
    }

    public Libro save(Libro libro) {
        listaLibros.add(libro);
        return libro;
    }

    public Libro update(Libro libro) {
        Libro existing = findById(libro.getId());
        if (existing != null) {
            if (libro.getTitulo() != null)
                existing.setTitulo(libro.getTitulo());
            if (libro.getAutor() != null)
                existing.setAutor(libro.getAutor());
            if (libro.getIsbn() != null)
                existing.setIsbn(libro.getIsbn());
            if (libro.getEditorial() != null)
                existing.setEditorial(libro.getEditorial());
            if (libro.getFechaPublicacion() != null)
                existing.setFechaPublicacion(libro.getFechaPublicacion());
            return existing;
        }
        return null;
    }

    public void deleteById(int id) {
        listaLibros.removeIf(x -> x.getId() == id);
    }

}
