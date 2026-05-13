package co.edu.unbosque.dto;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Clase DTO para transferencia de datos de noticias.
 */
public class NoticiaDTO {

	/**
	 * Identificador único de la noticia.
	 */
	private Long id;

	/**
	 * Título de la noticia.
	 */
	private String titulo;

	/**
	 * Contenido de la noticia.
	 */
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
	public NoticiaDTO() {
	}

	/**
	 * Constructor con parámetros.
	 * 
	 * @param titulo Título de la noticia
	 * @param contenido Contenido de la noticia
	 * @param autor Autor de la noticia
	 * @param fechaPublicacion Fecha de publicación
	 */
	public NoticiaDTO(String titulo, String contenido, String autor, LocalDate fechaPublicacion) {
		this.titulo = titulo;
		this.contenido = contenido;
		this.autor = autor;
		this.fechaPublicacion = fechaPublicacion;
	}

	/**
	 * Obtiene el id.
	 * 
	 * @return id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Establece el id.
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

		NoticiaDTO other = (NoticiaDTO) obj;

		return Objects.equals(autor, other.autor)
				&& Objects.equals(contenido, other.contenido)
				&& Objects.equals(fechaPublicacion, other.fechaPublicacion)
				&& Objects.equals(id, other.id)
				&& Objects.equals(titulo, other.titulo);
	}

	@Override
	public String toString() {
		return "NoticiaDTO [id="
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