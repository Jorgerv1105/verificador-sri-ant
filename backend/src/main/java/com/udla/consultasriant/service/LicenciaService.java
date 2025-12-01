package com.udla.consultasriant.service;

import com.udla.consultasriant.client.AntClient;
import com.udla.consultasriant.dto.LicenciaDTO;
import org.springframework.stereotype.Service;

@Service
public class LicenciaService {

    private final AntClient antClient;

    public LicenciaService(AntClient antClient) {
        this.antClient = antClient;
    }

    public LicenciaDTO obtenerPuntosLicencia(String cedula) {
        return antClient.obtenerPuntosPorCedula(cedula);
    }
}
