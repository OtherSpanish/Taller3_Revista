package co.edu.unbosque.revista.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import co.edu.unbosque.dto.UserDTO;
import co.edu.unbosque.revista.service.AuthService;

/**
 * Controlador encargado de la autenticación de usuarios.
 * Maneja login y registro utilizando JWT.
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = { "http://localhost:4200", "http://localhost:8080", "*" })
public class AuthController {

	@Autowired
	private AuthService authService;

	/**
	 * Endpoint para registrar usuarios.
	 * 
	 * @param userDTO datos del usuario
	 * @return token JWT generado
	 */
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody UserDTO userDTO) {

		try {

			String token = authService.register(userDTO);

			return ResponseEntity.ok(token);

		} catch (Exception e) {

			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	/**
	 * Endpoint para login.
	 * 
	 * @param userDTO credenciales del usuario
	 * @return token JWT
	 */
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserDTO userDTO) {

		try {

			String token = authService.login(userDTO);

			return ResponseEntity.ok(token);

		} catch (Exception e) {

			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
}