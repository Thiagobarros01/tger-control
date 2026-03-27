package br.com.tgercontrol.modulo.configuracao.repository;

import br.com.tgercontrol.modulo.configuracao.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}
