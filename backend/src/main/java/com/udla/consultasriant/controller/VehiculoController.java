package com.udla.consultasriant.controller;

import com.udla.consultasriant.dto.VehiculoDTO;
import com.udla.consultasriant.service.VehiculoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehiculo")
@CrossOrigin(origins = "*")
public class VehiculoController {

    private final VehiculoService service;

    public VehiculoController(VehiculoService service) {
        this.service = service;
    }

    @GetMapping("/{placa}")
    public VehiculoDTO obtener(@PathVariable String placa) {
        return service.obtenerDatosVehiculo(placa);
    }
}
