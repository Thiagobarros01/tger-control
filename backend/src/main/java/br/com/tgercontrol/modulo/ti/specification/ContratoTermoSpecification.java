package br.com.tgercontrol.modulo.ti.specification;

import br.com.tgercontrol.modulo.ti.dto.ContratoTermoFiltro;
import br.com.tgercontrol.modulo.ti.entity.ContratoTermo;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

public class ContratoTermoSpecification {

    public static Specification<ContratoTermo> comFiltro(ContratoTermoFiltro filtro, List<Long> responsaveisPermitidos) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filtro.getTipoTermo() != null) {
                predicates.add(cb.equal(root.get("tipoTermo"), filtro.getTipoTermo()));
            }
            if (filtro.getStatus() != null) {
                predicates.add(cb.equal(root.get("status"), filtro.getStatus()));
            }
            if (filtro.getResponsavelId() != null) {
                predicates.add(cb.equal(root.get("responsavel").get("id"), filtro.getResponsavelId()));
            }
            if (filtro.getEquipamentoId() != null) {
                predicates.add(cb.equal(root.get("equipamento").get("id"), filtro.getEquipamentoId()));
            }

            if (responsaveisPermitidos != null && !responsaveisPermitidos.isEmpty()) {
                predicates.add(root.get("responsavel").get("id").in(responsaveisPermitidos));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
