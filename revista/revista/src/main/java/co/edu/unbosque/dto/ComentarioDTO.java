package co.edu.unbosque.dto;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Clase DTO para transferencia de datos de comentarios.
 */
public class ComentarioDTO {

	/**
	 * Identificador único del comentario.
	 */
	private Long id;

	/**
	 * Contenido del comentario.
	 */
	private String contenido;

	/**
	 * Fecha del comentario.
	 */
	private LocalDate fecha;

	/**
	 * Id del usuario que realizó el comentario.
	 */
	private Long usuarioId;

	/**
	 * Username del usuario que realizó el comentario.
	 */
	private String username;

	/**
	 * Id de la noticia comentada.
	 */
	private Long noticiaId;

	/**
	 * Constructor por defecto.
	 */
	public ComentarioDTO() {
	}

	/**
	 * Constructor con parámetros.
	 * 
	 * @param contenido Contenido del comentario
	 * @param fecha Fecha del comentario
	 * @param usuarioId Id del usuario
	 * @param username Username del usuario
	 * @param noticiaId Id de la noticia
	 */
	public ComentarioDTO(String contenido, LocalDate fecha, Long usuarioId, String username,
			Long noticiaId) {

		this.contenido = contenido;
		this.fecha = fecha;
		this.usuarioId = usuarioId;
		this.username = username;
		this.noticiaId = noticiaId;
	}

	/**
	 * Obtiene el id del comentario.
	 * 
	 * @return id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Establece el id del comentario.
	 * 
	 * @param id nuevo id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Obtiene el contenido.
	 * 
	 * @return contenido
	 */
	public String getContenido() {
		return contenido;
	}

	/**
	 * Establece el contenido.
	 * 
	 * @param contenido nuevo contenido
	 */
	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	/**
	 * Obtiene la fecha.
	 * 
	 * @return fecha
	 */
	public LocalDate getFecha() {
		return fecha;
	}

	/**
	 * Establece la fecha.
	 * 
	 * @param fecha nueva fecha
	 */
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	/**
	 * Obtiene el id del usuario.
	 * 
	 * @return usuarioId
	 */
	public Long getUsuarioId() {
		return usuarioId;
	}

	/**
	 * Establece el id del usuario.
	 * 
	 * @param usuarioId nuevo id
	 */
	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}

	/**
	 * Obtiene el username.
	 * 
	 * @return username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * Establece el username.
	 * 
	 * @param username nuevo username
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * Obtiene el id de la noticia.
	 * 
	 * @return noticiaId
	 */
	public Long getNoticiaId() {
		return noticiaId;
	}

	/**
	 * Establece el id de la noticia.
	 * 
	 * @param noticiaId nuevo id
	 */
	public void setNoticiaId(Long noticiaId) {
		this.noticiaId = noticiaId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(contenido, fecha, id, noticiaId, usuarioId, username);
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj)
			return true;

		if (obj == null)
			return false;

		if (getClass() != obj.getClass())
			return false;

		ComentarioDTO other = (ComentarioDTO) obj;

		return Objects.equals(contenido, other.contenido)
				&& Objects.equals(fecha, other.fecha)
				&& Objects.equals(id, other.id)
				&& Objects.equals(noticiaId, other.noticiaId)
				&& Objects.equals(usuarioId, other.usuarioId)
				&& Objects.equals(username, other.username);
	}

	@Override
	public String toString() {
		return "ComentarioDTO [id="
				+ id
				+ ", contenido="
				+ contenido
				+ ", fecha="
				+ fecha
				+ ", usuarioId="
				+ usuarioId
				+ ", username="
				+ username
				+ ", noticiaId="
				+ noticiaId
				+ "]";
	}
}