package com.ecogest.ecogestresiduos.entity;

import com.ecogest.ecogestresiduos.enums.EstadoReporte;
import com.ecogest.ecogestresiduos.enums.TipoResiduo;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reportes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(length = 500)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    private TipoResiduo tipoResiduo;

    private String direccion;

    private Double latitud;
    private Double longitud;

    @Enumerated(EnumType.STRING)
    private EstadoReporte estado;

    private Integer prioridad; // 1 = alta, 5 = baja

    private LocalDateTime fechaCreacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
}
