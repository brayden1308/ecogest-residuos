package com.ecogest.ecogestresiduos.service;

import com.ecogest.ecogestresiduos.dto.UsuarioCreateDTO;
import com.ecogest.ecogestresiduos.entity.Usuario;
import com.ecogest.ecogestresiduos.enums.TipoUsuario;
import com.ecogest.ecogestresiduos.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario crearUsuario(UsuarioCreateDTO dto) {
        if (usuarioRepository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        Usuario usuario = Usuario.builder()
                .nombre(dto.nombre())
                .email(dto.email())
                .password(dto.password()) // luego encriptamos
                .tipoUsuario(dto.tipoUsuario() != null ? dto.tipoUsuario() : TipoUsuario.CIUDADANO)
                .telefono(dto.telefono())
                .direccion(dto.direccion())
                .build();

        return usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
}
