package co.edu.unbosque.dto;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Clase DTO para transferencia de datos de horóscopos.
 */
public class HoroscopoDTO {

	/**
	 * Identificador único del horóscopo.
	 */
	private Long id;

	/**
	 * Signo zodiacal.
	 */
	private String signo;

	/**
	 * Descripción o mensaje del horóscopo.
	 */
	private String descripcion;

	/**
	 * Fecha del horóscopo.
	 */
	private LocalDate fecha;

	/**
	 * Constructor por defecto.
	 */
	public HoroscopoDTO() {
	}

	/**
	 * Constructor con parámetros.
	 * 
	 * @param signo Signo zodiacal
	 * @param descripcion Mensaje del horóscopo
	 * @param fecha Fecha del horóscopo
	 */
	public HoroscopoDTO(String signo, String descripcion, LocalDate fecha) {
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
	 * Obtiene el signo zodiacal.
	 * 
	 * @return signo
	 */
	public String getSigno() {
		return signo;
	}

	/**
	 * Establece el signo zodiacal.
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

		HoroscopoDTO other = (HoroscopoDTO) obj;

		return Objects.equals(descripcion, other.descripcion)
				&& Objects.equals(fecha, other.fecha)
				&& Objects.equals(id, other.id)
				&& Objects.equals(signo, other.signo);
	}

	@Override
	public String toString() {
		return "HoroscopoDTO [id="
				+ id
				+ ", signo="
				+ signo
				+ ", fecha="
				+ fecha
				+ "]";
	}
}