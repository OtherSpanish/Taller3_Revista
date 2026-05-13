package co.edu.unbosque.revista.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.unbosque.revista.entity.Comentario;

/**
 * Repositorio encargado de las operaciones de base de datos
 * relacionadas con comentarios.
 */
@Repository
public interface ComentarioRepository
		extends JpaRepository<Comentario, Long> {

	/**
	 * Obtiene todos los comentarios pertenecientes
	 * a una noticia.
	 * 
	 * @param noticiaId id de la noticia
	 * @return lista de comentarios
	 */
	List<Comentario> findByNoticiaId(Long noticiaId);
}