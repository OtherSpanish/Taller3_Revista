package co.edu.unbosque.revista.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.unbosque.dto.ComentarioDTO;
import co.edu.unbosque.revista.entity.Comentario;
import co.edu.unbosque.revista.entity.Noticia;
import co.edu.unbosque.revista.entity.User;
import co.edu.unbosque.revista.repository.ComentarioRepository;
import co.edu.unbosque.revista.repository.NoticiaRepository;
import co.edu.unbosque.revista.repository.UserRepository;

/**
 * Servicio encargado de la lógica de negocio de comentarios.
 */
@Service
public class ComentarioService {

	@Autowired
	private ComentarioRepository comentarioRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private NoticiaRepository noticiaRepository;

	/**
	 * Obtiene todos los comentarios.
	 * 
	 * @return lista de comentarios DTO
	 */
	public List<ComentarioDTO> getAllComentarios() {

		List<Comentario> lista = comentarioRepository.findAll();

		List<ComentarioDTO> respuesta = new ArrayList<>();

		for (Comentario comentario : lista) {

			respuesta.add(convertToDTO(comentario));
		}

		return respuesta;
	}

	/**
	 * Obtiene un comentario por id.
	 * 
	 * @param id id del comentario
	 * @return comentario DTO
	 * @throws Exception si no existe
	 */
	public ComentarioDTO getComentarioById(Long id) throws Exception {

		Comentario comentario = comentarioRepository.findById(id)
				.orElseThrow(() ->
						new Exception("Comentario no encontrado"));

		return convertToDTO(comentario);
	}

	/**
	 * Obtiene comentarios por noticia.
	 * 
	 * @param noticiaId id de la noticia
	 * @return lista de comentarios
	 */
	public List<ComentarioDTO> getComentariosByNoticia(Long noticiaId) {

		List<Comentario> lista =
				comentarioRepository.findByNoticiaId(noticiaId);

		List<ComentarioDTO> respuesta = new ArrayList<>();

		for (Comentario comentario : lista) {

			respuesta.add(convertToDTO(comentario));
		}

		return respuesta;
	}

	/**
	 * Crea un comentario.
	 * 
	 * @param comentarioDTO datos del comentario
	 * @return comentario creado
	 * @throws Exception si usuario o noticia no existen
	 */
	public ComentarioDTO createComentario(
			ComentarioDTO comentarioDTO) throws Exception {

		User usuario = userRepository.findById(
				comentarioDTO.getUsuarioId())
				.orElseThrow(() ->
						new Exception("Usuario no encontrado"));

		Noticia noticia = noticiaRepository.findById(
				comentarioDTO.getNoticiaId())
				.orElseThrow(() ->
						new Exception("Noticia no encontrada"));

		Comentario comentario = new Comentario();

		comentario.setContenido(comentarioDTO.getContenido());

		comentario.setFecha(comentarioDTO.getFecha());

		comentario.setUsuario(usuario);

		comentario.setNoticia(noticia);

		return convertToDTO(
				comentarioRepository.save(comentario));
	}

	/**
	 * Actualiza un comentario.
	 * 
	 * @param id id del comentario
	 * @param comentarioDTO nuevos datos
	 * @return comentario actualizado
	 * @throws Exception si no existe
	 */
	public ComentarioDTO updateComentario(
			Long id,
			ComentarioDTO comentarioDTO) throws Exception {

		Comentario comentario = comentarioRepository.findById(id)
				.orElseThrow(() ->
						new Exception("Comentario no encontrado"));

		comentario.setContenido(comentarioDTO.getContenido());

		comentario.setFecha(comentarioDTO.getFecha());

		return convertToDTO(
				comentarioRepository.save(comentario));
	}

	/**
	 * Elimina un comentario.
	 * 
	 * @param id id del comentario
	 * @throws Exception si no existe
	 */
	public void deleteComentario(Long id) throws Exception {

		Comentario comentario = comentarioRepository.findById(id)
				.orElseThrow(() ->
						new Exception("Comentario no encontrado"));

		comentarioRepository.delete(comentario);
	}

	/**
	 * Convierte entidad a DTO.
	 * 
	 * @param comentario entidad
	 * @return DTO
	 */
	private ComentarioDTO convertToDTO(
			Comentario comentario) {

		ComentarioDTO dto = new ComentarioDTO();

		dto.setId(comentario.getId());

		dto.setContenido(comentario.getContenido());

		dto.setFecha(comentario.getFecha());

		dto.setUsuarioId(comentario.getUsuario().getId());

		dto.setUsername(comentario.getUsuario().getUsername());

		dto.setNoticiaId(comentario.getNoticia().getId());

		return dto;
	}
}