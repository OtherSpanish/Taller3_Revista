package co.edu.unbosque.revista.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.unbosque.dto.NoticiaDTO;
import co.edu.unbosque.revista.entity.Noticia;
import co.edu.unbosque.revista.repository.NoticiaRepository;

/**
 * Servicio encargado de la lógica de negocio de noticias.
 */
@Service
public class NoticiaService {

	@Autowired
	private NoticiaRepository noticiaRepository;

	/**
	 * Obtiene todas las noticias.
	 * 
	 * @return lista de noticias DTO
	 */
	public List<NoticiaDTO> getAllNoticias() {

		List<Noticia> lista = noticiaRepository.findAll();

		List<NoticiaDTO> respuesta = new ArrayList<>();

		for (Noticia noticia : lista) {

			respuesta.add(convertToDTO(noticia));
		}

		return respuesta;
	}

	/**
	 * Obtiene una noticia por id.
	 * 
	 * @param id id de la noticia
	 * @return noticia DTO
	 * @throws Exception si no existe
	 */
	public NoticiaDTO getNoticiaById(Long id) throws Exception {

		Noticia noticia = noticiaRepository.findById(id)
				.orElseThrow(() ->
						new Exception("Noticia no encontrada"));

		return convertToDTO(noticia);
	}

	/**
	 * Crea una noticia.
	 * 
	 * @param noticiaDTO datos de la noticia
	 * @return noticia creada
	 */
	public NoticiaDTO createNoticia(
			NoticiaDTO noticiaDTO) {

		Noticia noticia = new Noticia();

		noticia.setTitulo(noticiaDTO.getTitulo());

		noticia.setContenido(noticiaDTO.getContenido());

		noticia.setAutor(noticiaDTO.getAutor());

		noticia.setFechaPublicacion(
				noticiaDTO.getFechaPublicacion());

		return convertToDTO(
				noticiaRepository.save(noticia));
	}

	/**
	 * Actualiza una noticia.
	 * 
	 * @param id id
	 * @param noticiaDTO nuevos datos
	 * @return noticia actualizada
	 * @throws Exception si no existe
	 */
	public NoticiaDTO updateNoticia(
			Long id,
			NoticiaDTO noticiaDTO) throws Exception {

		Noticia noticia = noticiaRepository.findById(id)
				.orElseThrow(() ->
						new Exception("Noticia no encontrada"));

		noticia.setTitulo(noticiaDTO.getTitulo());

		noticia.setContenido(noticiaDTO.getContenido());

		noticia.setAutor(noticiaDTO.getAutor());

		noticia.setFechaPublicacion(
				noticiaDTO.getFechaPublicacion());

		return convertToDTO(
				noticiaRepository.save(noticia));
	}

	/**
	 * Elimina una noticia.
	 * 
	 * @param id id
	 * @throws Exception si no existe
	 */
	public void deleteNoticia(Long id) throws Exception {

		Noticia noticia = noticiaRepository.findById(id)
				.orElseThrow(() ->
						new Exception("Noticia no encontrada"));

		noticiaRepository.delete(noticia);
	}

	/**
	 * Convierte entidad a DTO.
	 * 
	 * @param noticia entidad
	 * @return DTO
	 */
	private NoticiaDTO convertToDTO(
			Noticia noticia) {

		NoticiaDTO dto = new NoticiaDTO();

		dto.setId(noticia.getId());

		dto.setTitulo(noticia.getTitulo());

		dto.setContenido(noticia.getContenido());

		dto.setAutor(noticia.getAutor());

		dto.setFechaPublicacion(
				noticia.getFechaPublicacion());

		return dto;
	}
}