package com.udla.consultasriant.dto;

import lombok.Data;

@Data
public class VehiculoDTO {
    private String placa;
    private String marca;
    private String modelo;
    private Integer anio;
    private String pais;
    private Integer ultimoAnioPagado;
    private String clase;
    private String servicio;
    private String canton;
    private String estadoExoneracion;
    private String jsonOriginal;
}
