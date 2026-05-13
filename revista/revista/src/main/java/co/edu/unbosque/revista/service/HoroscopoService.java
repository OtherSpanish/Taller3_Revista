package co.edu.unbosque.revista.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.unbosque.dto.HoroscopoDTO;
import co.edu.unbosque.revista.entity.Horoscopo;
import co.edu.unbosque.revista.repository.HoroscopoRepository;

/**
 * Servicio encargado de la lógica de negocio de horóscopos.
 */
@Service
public class HoroscopoService {

	@Autowired
	private HoroscopoRepository horoscopoRepository;

	/**
	 * Obtiene todos los horóscopos.
	 * 
	 * @return lista de horóscopos DTO
	 */
	public List<HoroscopoDTO> getAllHoroscopos() {

		List<Horoscopo> lista = horoscopoRepository.findAll();

		List<HoroscopoDTO> respuesta = new ArrayList<>();

		for (Horoscopo horoscopo : lista) {

			respuesta.add(convertToDTO(horoscopo));
		}

		return respuesta;
	}

	/**
	 * Obtiene un horóscopo por id.
	 * 
	 * @param id id del horóscopo
	 * @return horóscopo DTO
	 * @throws Exception si no existe
	 */
	public HoroscopoDTO getHoroscopoById(Long id) throws Exception {

		Horoscopo horoscopo = horoscopoRepository.findById(id)
				.orElseThrow(() ->
						new Exception("Horóscopo no encontrado"));

		return convertToDTO(horoscopo);
	}

	/**
	 * Obtiene horóscopos por signo.
	 * 
	 * @param signo signo zodiacal
	 * @return lista de horóscopos
	 */
	public List<HoroscopoDTO> getHoroscoposBySigno(String signo) {

		List<Horoscopo> lista =
				horoscopoRepository.findBySignoIgnoreCase(signo);

		List<HoroscopoDTO> respuesta = new ArrayList<>();

		for (Horoscopo horoscopo : lista) {

			respuesta.add(convertToDTO(horoscopo));
		}

		return respuesta;
	}

	/**
	 * Crea un horóscopo.
	 * 
	 * @param horoscopoDTO datos
	 * @return horóscopo creado
	 */
	public HoroscopoDTO createHoroscopo(
			HoroscopoDTO horoscopoDTO) {

		Horoscopo horoscopo = new Horoscopo();

		horoscopo.setSigno(horoscopoDTO.getSigno());

		horoscopo.setDescripcion(
				horoscopoDTO.getDescripcion());

		horoscopo.setFecha(horoscopoDTO.getFecha());

		return convertToDTO(
				horoscopoRepository.save(horoscopo));
	}

	/**
	 * Actualiza un horóscopo.
	 * 
	 * @param id id
	 * @param horoscopoDTO nuevos datos
	 * @return horóscopo actualizado
	 * @throws Exception si no existe
	 */
	public HoroscopoDTO updateHoroscopo(
			Long id,
			HoroscopoDTO horoscopoDTO) throws Exception {

		Horoscopo horoscopo = horoscopoRepository.findById(id)
				.orElseThrow(() ->
						new Exception("Horóscopo no encontrado"));

		horoscopo.setSigno(horoscopoDTO.getSigno());

		horoscopo.setDescripcion(
				horoscopoDTO.getDescripcion());

		horoscopo.setFecha(horoscopoDTO.getFecha());

		return convertToDTO(
				horoscopoRepository.save(horoscopo));
	}

	/**
	 * Elimina un horóscopo.
	 * 
	 * @param id id
	 * @throws Exception si no existe
	 */
	public void deleteHoroscopo(Long id) throws Exception {

		Horoscopo horoscopo = horoscopoRepository.findById(id)
				.orElseThrow(() ->
						new Exception("Horóscopo no encontrado"));

		horoscopoRepository.delete(horoscopo);
	}

	/**
	 * Convierte entidad a DTO.
	 * 
	 * @param horoscopo entidad
	 * @return DTO
	 */
	private HoroscopoDTO convertToDTO(
			Horoscopo horoscopo) {

		HoroscopoDTO dto = new HoroscopoDTO();

		dto.setId(horoscopo.getId());

		dto.setSigno(horoscopo.getSigno());

		dto.setDescripcion(
				horoscopo.getDescripcion());

		dto.setFecha(horoscopo.getFecha());

		return dto;
	}
}