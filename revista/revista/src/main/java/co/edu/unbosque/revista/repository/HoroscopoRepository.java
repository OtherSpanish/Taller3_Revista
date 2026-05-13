package co.edu.unbosque.revista.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.unbosque.revista.entity.Horoscopo;

/**
 * Repositorio encargado de las operaciones de base de datos
 * relacionadas con horóscopos.
 */
@Repository
public interface HoroscopoRepository
		extends JpaRepository<Horoscopo, Long> {

	/**
	 * Busca horóscopos por signo zodiacal.
	 * 
	 * @param signo signo zodiacal
	 * @return lista de horóscopos
	 */
	List<Horoscopo> findBySignoIgnoreCase(String signo);

	/**
	 * Busca horóscopos por fecha.
	 * 
	 * @param fecha fecha del horóscopo
	 * @return lista de horóscopos
	 */
	List<Horoscopo> findByFecha(LocalDate fecha);

	/**
	 * Busca horóscopos por signo y fecha.
	 * 
	 * @param signo signo zodiacal
	 * @param fecha fecha
	 * @return lista de horóscopos
	 */
	List<Horoscopo> findBySignoIgnoreCaseAndFecha(
			String signo,
			LocalDate fecha);
}