package com.udla.consultasriant.client;

import com.udla.consultasriant.dto.LicenciaDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class AntClientCacheProxy implements AntClient {

    private final AntHttpClient delegate;

    public AntClientCacheProxy(AntHttpClient delegate) {
        this.delegate = delegate;
    }

    @Override
    @Cacheable(value = "licencias", key = "#cedula")
    public LicenciaDTO obtenerPuntosPorCedula(String cedula) {
        return delegate.obtenerPuntosPorCedula(cedula);
    }
}
