package br.com.tgercontrol.modulo.configuracao.repository;

import br.com.tgercontrol.modulo.configuracao.entity.Papel;
import br.com.tgercontrol.modulo.configuracao.entity.Usuario;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    List<Usuario> findDistinctByRolesIn(Set<Papel> roles);
}
