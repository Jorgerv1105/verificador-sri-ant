package com.udla.consultasriant.service;

import com.udla.consultasriant.client.SRIVehiculoClient;
import com.udla.consultasriant.dto.VehiculoDTO;
import org.springframework.stereotype.Service;

@Service
public class VehiculoService {

    private final SRIVehiculoClient client;

    public VehiculoService(SRIVehiculoClient client) {
        this.client = client;
    }

    public VehiculoDTO obtenerDatosVehiculo(String placa) {
        try {
            VehiculoDTO dto = client.obtenerPorPlaca(placa);
            if (dto.getJsonOriginal() == null) {
                throw new IllegalArgumentException("El SRI no devolvió información para la placa " + placa + ".");
            }
            return dto;
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("No se pudo consultar el SRI para la placa " + placa + ". Detalle técnico: " + e.getMessage());
        }
    }
}
