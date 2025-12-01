package com.udla.consultasriant.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LicenciaDTO {
    private String cedula;
    private Integer puntos;
    private LocalDateTime fechaActualizacion;
    private String fuente;
    private String htmlOriginal;
}
