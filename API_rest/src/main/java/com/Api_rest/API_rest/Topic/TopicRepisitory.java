package com.Api_rest.API_rest.Topic;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicRepisitory extends JpaRepository<Topic, Long> {
    boolean existsByTituloAndMensaje(String titulo, String mensaje);
}
