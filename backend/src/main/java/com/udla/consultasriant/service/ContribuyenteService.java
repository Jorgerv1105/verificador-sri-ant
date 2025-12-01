package com.udla.consultasriant.service;

import com.udla.consultasriant.client.SRIContribuyenteClient;
import com.udla.consultasriant.dto.ContribuyenteDTO;
import org.springframework.stereotype.Service;

@Service
public class ContribuyenteService {

    private final SRIContribuyenteClient client;

    public ContribuyenteService(SRIContribuyenteClient client) {
        this.client = client;
    }

    public ContribuyenteDTO verificarContribuyentePersonaNatural(String ruc) {
        try {
            boolean existe = client.existePorNumeroRuc(ruc);
            if (!existe) {
                throw new IllegalArgumentException("El RUC " + ruc + " no está registrado como contribuyente en el SRI.");
            }

            ContribuyenteDTO dto = client.obtenerPorNumeroRuc(ruc);
            if (dto == null || dto.getJsonOriginal() == null) {
                throw new IllegalArgumentException("El SRI no devolvió información detallada para el RUC " + ruc + ".");
            }

            boolean esPersonaNatural = false;
            if (dto.getTipoContribuyente() != null &&
                    dto.getTipoContribuyente().toUpperCase().contains("NATURAL")) {
                esPersonaNatural = true;
            } else if (dto.getJsonOriginal() != null &&
                    dto.getJsonOriginal().toUpperCase().contains("PERSONA NATURAL")) {
                esPersonaNatural = true;
            }

            if (!esPersonaNatural) {
                throw new IllegalArgumentException("El RUC " + ruc + " no corresponde a una persona natural según la respuesta del SRI.");
            }

            return dto;
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("No se pudo consultar el SRI para el RUC " + ruc + ". Detalle técnico: " + e.getMessage());
        }
    }
}
