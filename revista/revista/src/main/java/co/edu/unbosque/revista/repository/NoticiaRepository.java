package co.edu.unbosque.revista.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.unbosque.revista.entity.Noticia;

/**
 * Repositorio encargado de las operaciones de base de datos
 * relacionadas con noticias.
 */
@Repository
public interface NoticiaRepository
		extends JpaRepository<Noticia, Long> {

	/**
	 * Busca noticias por autor.
	 * 
	 * @param autor nombre del autor
	 * @return lista de noticias
	 */
	List<Noticia> findByAutor(String autor);

	/**
	 * Busca noticias por fecha de publicación.
	 * 
	 * @param fechaPublicacion fecha
	 * @return lista de noticias
	 */
	List<Noticia> findByFechaPublicacion(
			LocalDate fechaPublicacion);

	/**
	 * Busca noticias cuyo título contenga texto.
	 * 
	 * @param titulo texto del título
	 * @return lista de noticias
	 */
	List<Noticia> findByTituloContainingIgnoreCase(
			String titulo);
}