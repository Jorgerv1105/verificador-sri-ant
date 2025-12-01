package com.udla.consultasriant.dto;

import lombok.Data;

@Data
public class ContribuyenteDTO {
    private String ruc;
    private String nombre;
    private String tipoContribuyente;
    private String estado;
    private String jsonOriginal;
}
