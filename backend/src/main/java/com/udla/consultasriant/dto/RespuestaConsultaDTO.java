package com.udla.consultasriant.dto;

import lombok.Data;

@Data
public class RespuestaConsultaDTO {
    private String email;
    private ContribuyenteDTO contribuyente;
    private VehiculoDTO vehiculo;
    private LicenciaDTO licencia;
}
