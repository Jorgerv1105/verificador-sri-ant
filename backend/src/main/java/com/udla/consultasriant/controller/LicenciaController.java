package com.udla.consultasriant.controller;

import com.udla.consultasriant.dto.LicenciaDTO;
import com.udla.consultasriant.service.LicenciaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/licencia")
@CrossOrigin(origins = "*")
public class LicenciaController {

    private final LicenciaService service;

    public LicenciaController(LicenciaService service) {
        this.service = service;
    }

    @GetMapping("/{cedula}")
    public LicenciaDTO obtener(@PathVariable String cedula) {
        return service.obtenerPuntosLicencia(cedula);
    }
}
