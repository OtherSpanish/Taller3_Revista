package co.edu.unbosque.revista.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import co.edu.unbosque.dto.HoroscopoDTO;
import co.edu.unbosque.revista.service.HoroscopoService;

/**
 * Controlador encargado de gestionar los horóscopos.
 */
@RestController
@RequestMapping("/horoscopos")
@CrossOrigin(origins = { "http://localhost:4200", "http://localhost:8080", "*" })
public class HoroscopoController {

	@Autowired
	private HoroscopoService horoscopoService;

	/**
	 * Obtiene todos los horóscopos.
	 * 
	 * @return lista de horóscopos
	 */
	@GetMapping
	public ResponseEntity<List<HoroscopoDTO>> getAllHoroscopos() {

		return ResponseEntity.ok(
				horoscopoService.getAllHoroscopos());
	}

	/**
	 * Obtiene un horóscopo por id.
	 * 
	 * @param id id del horóscopo
	 * @return horóscopo encontrado
	 */
	@GetMapping("/{id}")
	public ResponseEntity<?> getHoroscopoById(
			@PathVariable Long id) {

		try {

			return ResponseEntity.ok(
					horoscopoService.getHoroscopoById(id));

		} catch (Exception e) {

			return ResponseEntity.badRequest()
					.body(e.getMessage());
		}
	}

	/**
	 * Obtiene horóscopos por signo.
	 * 
	 * @param signo signo zodiacal
	 * @return lista de horóscopos
	 */
	@GetMapping("/signo/{signo}")
	public ResponseEntity<List<HoroscopoDTO>> getHoroscoposBySigno(
			@PathVariable String signo) {

		return ResponseEntity.ok(
				horoscopoService.getHoroscoposBySigno(signo));
	}

	/**
	 * Crea un horóscopo.
	 * 
	 * Solo EDITOR y ADMINISTRATIVO deberían poder hacerlo.
	 * 
	 * @param horoscopoDTO datos del horóscopo
	 * @return horóscopo creado
	 */
	@PostMapping
	public ResponseEntity<?> createHoroscopo(
			@RequestBody HoroscopoDTO horoscopoDTO) {

		try {

			return ResponseEntity.ok(
					horoscopoService.createHoroscopo(horoscopoDTO));

		} catch (Exception e) {

			return ResponseEntity.badRequest()
					.body(e.getMessage());
		}
	}

	/**
	 * Actualiza un horóscopo.
	 * 
	 * @param id id del horóscopo
	 * @param horoscopoDTO nuevos datos
	 * @return horóscopo actualizado
	 */
	@PutMapping("/{id}")
	public ResponseEntity<?> updateHoroscopo(
			@PathVariable Long id,
			@RequestBody HoroscopoDTO horoscopoDTO) {

		try {

			return ResponseEntity.ok(
					horoscopoService.updateHoroscopo(id, horoscopoDTO));

		} catch (Exception e) {

			return ResponseEntity.badRequest()
					.body(e.getMessage());
		}
	}

	/**
	 * Elimina un horóscopo.
	 * 
	 * @param id id del horóscopo
	 * @return mensaje
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteHoroscopo(
			@PathVariable Long id) {

		try {

			horoscopoService.deleteHoroscopo(id);

			return ResponseEntity.ok(
					"Horóscopo eliminado correctamente");

		} catch (Exception e) {

			return ResponseEntity.badRequest()
					.body(e.getMessage());
		}
	}
}