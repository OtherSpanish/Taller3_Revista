package co.edu.unbosque.revista.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import co.edu.unbosque.dto.NoticiaDTO;
import co.edu.unbosque.revista.service.NoticiaService;

/**
 * Controlador encargado de gestionar las noticias.
 */
@RestController
@RequestMapping("/noticias")
@CrossOrigin(origins = { "http://localhost:4200", "http://localhost:8080", "*" })
public class NoticiaController {

	@Autowired
	private NoticiaService noticiaService;

	/**
	 * Obtiene todas las noticias.
	 * 
	 * @return lista de noticias
	 */
	@GetMapping
	public ResponseEntity<List<NoticiaDTO>> getAllNoticias() {

		return ResponseEntity.ok(noticiaService.getAllNoticias());
	}

	/**
	 * Obtiene una noticia por id.
	 * 
	 * @param id id de la noticia
	 * @return noticia encontrada
	 */
	@GetMapping("/{id}")
	public ResponseEntity<?> getNoticiaById(@PathVariable Long id) {

		try {

			return ResponseEntity.ok(noticiaService.getNoticiaById(id));

		} catch (Exception e) {

			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	/**
	 * Crea una noticia.
	 * 
	 * Solo EDITOR y ADMINISTRATIVO deberían poder hacerlo.
	 * 
	 * @param noticiaDTO datos de la noticia
	 * @return noticia creada
	 */
	@PostMapping
	public ResponseEntity<?> createNoticia(
			@RequestBody NoticiaDTO noticiaDTO) {

		try {

			return ResponseEntity.ok(
					noticiaService.createNoticia(noticiaDTO));

		} catch (Exception e) {

			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	/**
	 * Actualiza una noticia.
	 * 
	 * @param id id de la noticia
	 * @param noticiaDTO nuevos datos
	 * @return noticia actualizada
	 */
	@PutMapping("/{id}")
	public ResponseEntity<?> updateNoticia(
			@PathVariable Long id,
			@RequestBody NoticiaDTO noticiaDTO) {

		try {

			return ResponseEntity.ok(
					noticiaService.updateNoticia(id, noticiaDTO));

		} catch (Exception e) {

			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	/**
	 * Elimina una noticia.
	 * 
	 * @param id id de la noticia
	 * @return mensaje de eliminación
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteNoticia(@PathVariable Long id) {

		try {

			noticiaService.deleteNoticia(id);

			return ResponseEntity.ok("Noticia eliminada correctamente");

		} catch (Exception e) {

			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
}