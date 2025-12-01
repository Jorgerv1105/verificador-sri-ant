package com.udla.consultasriant.controller;

import com.udla.consultasriant.dto.ContribuyenteDTO;
import com.udla.consultasriant.service.ContribuyenteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contribuyente")
@CrossOrigin(origins = "*")
public class ContribuyenteController {

    private final ContribuyenteService service;

    public ContribuyenteController(ContribuyenteService service) {
        this.service = service;
    }

    @GetMapping("/{ruc}")
    public ContribuyenteDTO verificar(@PathVariable String ruc) {
        return service.verificarContribuyentePersonaNatural(ruc);
    }
}
