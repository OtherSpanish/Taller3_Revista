package co.edu.unbosque.revista.entity;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Clase que representa una noticia dentro de la revista.
 */
@Entity
public class Noticia {

	/**
	 * Identificador único de la noticia.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/**
	 * Título de la noticia.
	 */
	private String titulo;

	/**
	 * Contenido completo de la noticia.
	 */
	@Column(length = 5000)
	private String contenido;

	/**
	 * Autor de la noticia.
	 */
	private String autor;

	/**
	 * Fecha de publicación.
	 */
	private LocalDate fechaPublicacion;

	/**
	 * Constructor por defecto.
	 */
	public Noticia() {
	}

	/**
	 * Constructor con parámetros.
	 * 
	 * @param titulo Título de la noticia
	 * @param contenido Contenido de la noticia
	 * @param autor Autor de la noticia
	 * @param fechaPublicacion Fecha de publicación
	 */
	public Noticia(String titulo, String contenido, String autor, LocalDate fechaPublicacion) {
		this.titulo = titulo;
		this.contenido = contenido;
		this.autor = autor;
		this.fechaPublicacion = fechaPublicacion;
	}

	/**
	 * Obtiene el id de la noticia.
	 * 
	 * @return id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Establece el id de la noticia.
	 * 
	 * @param id nuevo id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Obtiene el título.
	 * 
	 * @return título
	 */
	public String getTitulo() {
		return titulo;
	}

	/**
	 * Establece el título.
	 * 
	 * @param titulo nuevo título
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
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
	 * Obtiene el autor.
	 * 
	 * @return autor
	 */
	public String getAutor() {
		return autor;
	}

	/**
	 * Establece el autor.
	 * 
	 * @param autor nuevo autor
	 */
	public void setAutor(String autor) {
		this.autor = autor;
	}

	/**
	 * Obtiene la fecha de publicación.
	 * 
	 * @return fecha de publicación
	 */
	public LocalDate getFechaPublicacion() {
		return fechaPublicacion;
	}

	/**
	 * Establece la fecha de publicación.
	 * 
	 * @param fechaPublicacion nueva fecha
	 */
	public void setFechaPublicacion(LocalDate fechaPublicacion) {
		this.fechaPublicacion = fechaPublicacion;
	}

	@Override
	public int hashCode() {
		return Objects.hash(autor, contenido, fechaPublicacion, id, titulo);
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj)
			return true;

		if (obj == null)
			return false;

		if (getClass() != obj.getClass())
			return false;

		Noticia other = (Noticia) obj;

		return Objects.equals(autor, other.autor)
				&& Objects.equals(contenido, other.contenido)
				&& Objects.equals(fechaPublicacion, other.fechaPublicacion)
				&& Objects.equals(id, other.id)
				&& Objects.equals(titulo, other.titulo);
	}

	@Override
	public String toString() {
		return "Noticia [id="
				+ id
				+ ", titulo="
				+ titulo
				+ ", autor="
				+ autor
				+ ", fechaPublicacion="
				+ fechaPublicacion
				+ "]";
	}
}