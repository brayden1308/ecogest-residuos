package com.ecogest.ecogestresiduos.service;

import com.ecogest.ecogestresiduos.enums.TipoResiduo;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    // Prioridad 1 = más urgente, 5 = menos urgente
    public int calcularPrioridad(TipoResiduo tipoResiduo, String descripcion) {
        int prioridadBase = switch (tipoResiduo) {
            case PELIGROSO -> 1;
            case ORGANICO -> 2;
            case RECICLABLE -> 3;
            case ORDINARIO -> 4;
        };

        String descLower = descripcion.toLowerCase();
        if (descLower.contains("mal olor") || descLower.contains("ratas") ||
                descLower.contains("fuego") || descLower.contains("humo")) {
            prioridadBase = Math.max(1, prioridadBase - 1);
        }

        return prioridadBase;
    }
}
