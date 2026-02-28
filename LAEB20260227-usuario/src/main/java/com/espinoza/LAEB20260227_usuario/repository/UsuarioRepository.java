package com.espinoza.LAEB20260227_usuario.repository;

import com.espinoza.LAEB20260227_usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}