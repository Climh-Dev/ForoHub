package com.aluracursos.ForoHub.dominio.topico;

import java.time.LocalDateTime;

public record DatosListadoTopico(
        Long id,
        String titulo,
        LocalDateTime fechaCreacion,
        StatusTopico status,
        String autor,
        String curso
) {
    public DatosListadoTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getFechaCreacion(),
                topico.getStatus(), topico.getAutor(), topico.getCurso());

    }
}
