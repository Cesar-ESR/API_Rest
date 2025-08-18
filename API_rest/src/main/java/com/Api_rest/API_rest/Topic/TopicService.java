package com.Api_rest.API_rest.Topic;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicService {
    @Autowired
    private TopicRepisitory topicRepository;
    public Topic crearTopico(Topic topic) {
        boolean existe = topicRepository.existsByTituloAndMensaje(topic.getTitulo(), topic.getMensaje());
        if (existe) {
            throw new RuntimeException("Ya existe un tópico con el mismo título y mensaje");
        }
        return topicRepository.save(topic);
    }

    public List<Topic> obtenerTodos() {
        return topicRepository.findAll();
    }

    public Topic obtenerPorId(Long id) {
        return topicRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
    }
    public void eliminarPorId(Long id) {
        Topic topico = topicRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con ID: " + id));
        topicRepository.delete(topico);
    }

    public Topic actualizarTopico(Long id, ActualizarTopicoDTO dto) {
        Topic topico = topicRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con ID: " + id));

        topico.setTitulo(dto.getTitulo());
        topico.setMensaje(dto.getMensaje());

        return topicRepository.save(topico);
    }

}
