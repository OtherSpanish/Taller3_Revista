package co.edu.unbosque.revista.entity;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Clase que representa un comentario realizado por un usuario
 * sobre una noticia de la revista.
 */
@Entity
public class Comentario {

	/**
	 * Identificador único del comentario.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/**
	 * Contenido del comentario.
	 */
	@Column(length = 1000)
	private String contenido;

	/**
	 * Fecha en la que se realizó el comentario.
	 */
	private LocalDate fecha;

	/**
	 * Usuario que realizó el comentario.
	 */
	@ManyToOne
	private User usuario;

	/**
	 * Noticia a la que pertenece el comentario.
	 */
	@ManyToOne
	private Noticia noticia;

	/**
	 * Constructor por defecto.
	 */
	public Comentario() {
	}

	/**
	 * Constructor con parámetros.
	 * 
	 * @param contenido Contenido del comentario
	 * @param fecha Fecha del comentario
	 * @param usuario Usuario que comenta
	 * @param noticia Noticia comentada
	 */
	public Comentario(String contenido, LocalDate fecha, User usuario, Noticia noticia) {
		this.contenido = contenido;
		this.fecha = fecha;
		this.usuario = usuario;
		this.noticia = noticia;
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
	 * Obtiene el usuario que realizó el comentario.
	 * 
	 * @return usuario
	 */
	public User getUsuario() {
		return usuario;
	}

	/**
	 * Establece el usuario del comentario.
	 * 
	 * @param usuario nuevo usuario
	 */
	public void setUsuario(User usuario) {
		this.usuario = usuario;
	}

	/**
	 * Obtiene la noticia comentada.
	 * 
	 * @return noticia
	 */
	public Noticia getNoticia() {
		return noticia;
	}

	/**
	 * Establece la noticia comentada.
	 * 
	 * @param noticia nueva noticia
	 */
	public void setNoticia(Noticia noticia) {
		this.noticia = noticia;
	}

	@Override
	public int hashCode() {
		return Objects.hash(contenido, fecha, id, noticia, usuario);
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj)
			return true;

		if (obj == null)
			return false;

		if (getClass() != obj.getClass())
			return false;

		Comentario other = (Comentario) obj;

		return Objects.equals(contenido, other.contenido)
				&& Objects.equals(fecha, other.fecha)
				&& Objects.equals(id, other.id)
				&& Objects.equals(noticia, other.noticia)
				&& Objects.equals(usuario, other.usuario);
	}

	@Override
	public String toString() {
		return "Comentario [id="
				+ id
				+ ", contenido="
				+ contenido
				+ ", fecha="
				+ fecha
				+ ", usuario="
				+ usuario.getUsername()
				+ "]";
	}
}