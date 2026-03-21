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
        listaLibros.add(new Libro(1, "978-84-376-0494-7", "Cien años de soledad", "Sudamericana",
                LocalDate.of(1967, 5, 30), "Gabriel García Márquez"));
        listaLibros.add(new Libro(2, "978-84-233-4233-5", "Rayuela", "Sudamericana", LocalDate.of(1963, 6, 28),
                "Julio Cortázar"));
        listaLibros.add(new Libro(3, "978-84-670-5974-2", "El amor en los tiempos del cólera", "Debolsillo",
                LocalDate.of(1985, 9, 5), "Gabriel García Márquez"));
        listaLibros.add(new Libro(4, "978-84-233-4233-5", "Rayuela", "Sudamericana", LocalDate.of(1963, 6, 28),
                "Julio Cortázar"));
        listaLibros.add(new Libro(5, "978-84-670-5974-2", "El amor en los tiempos del cólera", "Debolsillo",
                LocalDate.of(1985, 9, 5), "Gabriel García Márquez"));
    }

    public List<Libro> findAll() {
        return listaLibros;
    }

    public Libro findById(int id) {
        for (Libro libro : listaLibros) {
            if (libro.getId() == id) {
                return libro;
            }
        }

        return null;
    }

    public Libro findByIsbn(String isbn) {

        for (Libro libro : listaLibros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }

        return null;

        // return listaLibros.stream().filter(x -> isbn.equalsIgnoreCase(x.getIsbn())).findFirst().orElse(null);
    }

    public List<Libro> findByTituloContainingIgnoreCase(String titulo) {
        
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : listaLibros) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                return List.of(libro);
            }
        }
        return resultado;
    }

    public List<Libro> findByAutorContainingIgnoreCase(String autor) {

        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : listaLibros) {
            if (libro.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    public List<Libro> findByFechaPublicacion(LocalDate fechaPublicacion) {

        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : listaLibros) {
            if (libro.getFechaPublicacion().equals(fechaPublicacion)) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    public List<Libro> findByEditorialContainingIgnoreCase(String editorial) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : listaLibros) {
            if (libro.getEditorial().toLowerCase().contains(editorial.toLowerCase())) {
                resultado.add(libro);
            }
        }
        return resultado;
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
        Libro libroBD = findById(id);
        if (libroBD != null) {
            listaLibros.remove(libroBD);
        }
    }

}
