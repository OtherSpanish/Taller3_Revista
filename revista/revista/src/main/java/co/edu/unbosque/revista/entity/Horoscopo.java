package co.edu.unbosque.revista.entity;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Clase que representa un horóscopo dentro de la revista.
 */
@Entity
public class Horoscopo {

	/**
	 * Identificador único del horóscopo.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/**
	 * Signo zodiacal al que pertenece el horóscopo.
	 */
	private String signo;

	/**
	 * Descripción o mensaje del horóscopo.
	 */
	@Column(length = 3000)
	private String descripcion;

	/**
	 * Fecha del horóscopo.
	 */
	private LocalDate fecha;

	/**
	 * Constructor por defecto.
	 */
	public Horoscopo() {
	}

	/**
	 * Constructor con parámetros.
	 * 
	 * @param signo Signo zodiacal
	 * @param descripcion Mensaje del horóscopo
	 * @param fecha Fecha del horóscopo
	 */
	public Horoscopo(String signo, String descripcion, LocalDate fecha) {
		this.signo = signo;
		this.descripcion = descripcion;
		this.fecha = fecha;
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
	 * Obtiene el signo.
	 * 
	 * @return signo zodiacal
	 */
	public String getSigno() {
		return signo;
	}

	/**
	 * Establece el signo.
	 * 
	 * @param signo nuevo signo
	 */
	public void setSigno(String signo) {
		this.signo = signo;
	}

	/**
	 * Obtiene la descripción.
	 * 
	 * @return descripción
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Establece la descripción.
	 * 
	 * @param descripcion nueva descripción
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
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

	@Override
	public int hashCode() {
		return Objects.hash(descripcion, fecha, id, signo);
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj)
			return true;

		if (obj == null)
			return false;

		if (getClass() != obj.getClass())
			return false;

		Horoscopo other = (Horoscopo) obj;

		return Objects.equals(descripcion, other.descripcion)
				&& Objects.equals(fecha, other.fecha)
				&& Objects.equals(id, other.id)
				&& Objects.equals(signo, other.signo);
	}

	@Override
	public String toString() {
		return "Horoscopo [id="
				+ id
				+ ", signo="
				+ signo
				+ ", fecha="
				+ fecha
				+ "]";
	}
}