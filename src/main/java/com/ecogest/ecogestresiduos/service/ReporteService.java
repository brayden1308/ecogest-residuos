package com.ecogest.ecogestresiduos.service;

import com.ecogest.ecogestresiduos.dto.ReporteCreateDTO;
import com.ecogest.ecogestresiduos.entity.Reporte;
import com.ecogest.ecogestresiduos.entity.Usuario;
import com.ecogest.ecogestresiduos.enums.EstadoReporte;
import com.ecogest.ecogestresiduos.repository.ReporteRepository;
import com.ecogest.ecogestresiduos.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ReporteService {

    private final ReporteRepository reporteRepository;
    private final UsuarioRepository usuarioRepository;
    private final AIService aiService;

    public ReporteService(ReporteRepository reporteRepository,
                          UsuarioRepository usuarioRepository,
                          AIService aiService) {
        this.reporteRepository = reporteRepository;
        this.usuarioRepository = usuarioRepository;
        this.aiService = aiService;
    }

    public Reporte crearReporte(ReporteCreateDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.usuarioId())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        int prioridad = aiService.calcularPrioridad(dto.tipoResiduo(), dto.descripcion());

        Reporte reporte = Reporte.builder()
                .titulo(dto.titulo())
                .descripcion(dto.descripcion())
                .tipoResiduo(dto.tipoResiduo())
                .direccion(dto.direccion())
                .latitud(dto.latitud())
                .longitud(dto.longitud())
                .estado(EstadoReporte.PENDIENTE)
                .prioridad(prioridad)
                .fechaCreacion(LocalDateTime.now())
                .usuario(usuario)
                .build();

        return reporteRepository.save(reporte);
    }

    @Transactional(readOnly = true)
    public List<Reporte> listar() {
        return reporteRepository.findAll();
    }
}
