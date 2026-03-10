package com.aluracursos.ForoHub.dominio.topico;

import java.time.LocalDateTime;

public record DatosDetalladoTopico(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion
) {
    public DatosDetalladoTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getMensaje(), topico.getFechaCreacion());
    }
}

