package br.com.tgercontrol.modulo.ti.repository;

import br.com.tgercontrol.modulo.ti.entity.ContratoTermo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ContratoTermoRepository extends JpaRepository<ContratoTermo, Long>, JpaSpecificationExecutor<ContratoTermo> {
}
