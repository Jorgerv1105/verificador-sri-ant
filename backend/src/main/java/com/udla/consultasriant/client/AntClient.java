package com.udla.consultasriant.client;

import com.udla.consultasriant.dto.LicenciaDTO;

public interface AntClient {
    LicenciaDTO obtenerPuntosPorCedula(String cedula);
}
