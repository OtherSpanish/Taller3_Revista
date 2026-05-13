package co.edu.unbosque.revista.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import co.edu.unbosque.dto.ComentarioDTO;
import co.edu.unbosque.revista.service.ComentarioService;

/**
 * Controlador encargado de gestionar comentarios.
 */
@RestController
@RequestMapping("/comentarios")
@CrossOrigin(origins = { "http://localhost:4200", "http://localhost:8080", "*" })
public class ComentarioController {

	@Autowired
	private ComentarioService comentarioService;

	/**
	 * Obtiene todos los comentarios.
	 * 
	 * @return lista de comentarios
	 */
	@GetMapping
	public ResponseEntity<List<ComentarioDTO>> getAllComentarios() {

		return ResponseEntity.ok(
				comentarioService.getAllComentarios());
	}

	/**
	 * Obtiene un comentario por id.
	 * 
	 * @param id id del comentario
	 * @return comentario encontrado
	 */
	@GetMapping("/{id}")
	public ResponseEntity<?> getComentarioById(
			@PathVariable Long id) {

		try {

			return ResponseEntity.ok(
					comentarioService.getComentarioById(id));

		} catch (Exception e) {

			return ResponseEntity.badRequest()
					.body(e.getMessage());
		}
	}

	/**
	 * Obtiene todos los comentarios de una noticia.
	 * 
	 * @param noticiaId id de la noticia
	 * @return lista de comentarios
	 */
	@GetMapping("/noticia/{noticiaId}")
	public ResponseEntity<List<ComentarioDTO>> getComentariosByNoticia(
			@PathVariable Long noticiaId) {

		return ResponseEntity.ok(
				comentarioService.getComentariosByNoticia(noticiaId));
	}

	/**
	 * Crea un comentario.
	 * 
	 * Solo COMENTADOR y ADMINISTRATIVO deberían poder hacerlo.
	 * 
	 * @param comentarioDTO datos del comentario
	 * @return comentario creado
	 */
	@PostMapping
	public ResponseEntity<?> createComentario(
			@RequestBody ComentarioDTO comentarioDTO) {

		try {

			return ResponseEntity.ok(
					comentarioService.createComentario(comentarioDTO));

		} catch (Exception e) {

			return ResponseEntity.badRequest()
					.body(e.getMessage());
		}
	}

	/**
	 * Actualiza un comentario.
	 * 
	 * @param id id del comentario
	 * @param comentarioDTO nuevos datos
	 * @return comentario actualizado
	 */
	@PutMapping("/{id}")
	public ResponseEntity<?> updateComentario(
			@PathVariable Long id,
			@RequestBody ComentarioDTO comentarioDTO) {

		try {

			return ResponseEntity.ok(
					comentarioService.updateComentario(id, comentarioDTO));

		} catch (Exception e) {

			return ResponseEntity.badRequest()
					.body(e.getMessage());
		}
	}

	/**
	 * Elimina un comentario.
	 * 
	 * @param id id del comentario
	 * @return mensaje
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteComentario(
			@PathVariable Long id) {

		try {

			comentarioService.deleteComentario(id);

			return ResponseEntity.ok(
					"Comentario eliminado correctamente");

		} catch (Exception e) {

			return ResponseEntity.badRequest()
					.body(e.getMessage());
		}
	}
}