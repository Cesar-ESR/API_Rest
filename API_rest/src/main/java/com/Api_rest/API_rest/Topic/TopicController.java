package com.Api_rest.API_rest.Topic;

import com.Api_rest.API_rest.User.User;
import com.Api_rest.API_rest.User.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/topics")
public class TopicController {
    @Autowired
    private TopicService topicService;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private UserRepository usuarioRepository;
    @PreAuthorize("hasAnyRole('MODERATOR', 'ADMIN')")
    @PostMapping
    @Operation(summary = "Crear un nuevo tópico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tópico creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos en la solicitud"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "No autorizado para crear tópicos"),
            @ApiResponse(responseCode = "404", description = "Curso o autor no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public Topic crearTopico(@Valid @RequestBody CrearTopicoRequest request) {
        Topic topico = new Topic();
        topico.setTitulo(request.getTitulo());
        topico.setMensaje(request.getMensaje());
        topico.setCurso(cursoRepository.findById(request.getCursoId()).orElseThrow());
        topico.setAutor(usuarioRepository.findById(request.getAutorId()).orElseThrow());
        return topicService.crearTopico(topic);
    }
    @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'ADMIN')")
    @GetMapping
    @Operation(summary = "Obtener todos los tópicos")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de tópicos obtenida"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "No autorizado para ver tópicos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    public List<Topic> obtenerTopicos() {
        return topicService.obtenerTodos();
    }

    @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'ADMIN')")
    @GetMapping("/{id}")
    @Operation(summary = "Obtener tópico por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tópico obtenido exitosamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "No autorizado para ver el tópico"),
            @ApiResponse(responseCode = "404", description = "Tópico no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    public Topic obtenerTopicoPorId(@PathVariable Long id) {
        return topicService.obtenerPorId(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar tópico por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tópico eliminado exitosamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "No autorizado para eliminar tópicos"),
            @ApiResponse(responseCode = "404", description = "Tópico no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<?> eliminarTopico(@PathVariable Long id) {
        topicService.eliminarPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topic> actualizarTopico(@PathVariable Long id, @RequestBody ActualizarTopicoDTO dto) {
        Topic actualizado = topicService.actualizarTopico(id, dto);
        return ResponseEntity.ok(actualizado);
    }
}
