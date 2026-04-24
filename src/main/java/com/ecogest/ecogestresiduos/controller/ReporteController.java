package com.ecogest.ecogestresiduos.controller;

import com.ecogest.ecogestresiduos.dto.ReporteCreateDTO;
import com.ecogest.ecogestresiduos.entity.Reporte;
import com.ecogest.ecogestresiduos.service.ReporteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @PostMapping
    public ResponseEntity<Reporte> crear(@Valid @RequestBody ReporteCreateDTO dto) {
        Reporte creado = reporteService.crearReporte(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping
    public ResponseEntity<List<Reporte>> listar() {
        return ResponseEntity.ok(reporteService.listar());
    }
}
