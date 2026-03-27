package br.com.tgercontrol.modulo.ti.specification;

import br.com.tgercontrol.modulo.ti.dto.EquipamentoFiltro;
import br.com.tgercontrol.modulo.ti.entity.Equipamento;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

public class EquipamentoSpecification {

    public static Specification<Equipamento> comFiltro(EquipamentoFiltro filtro, List<Long> responsaveisPermitidos) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filtro.getDescricao() != null && !filtro.getDescricao().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("descricao")), "%" + filtro.getDescricao().toLowerCase() + "%"));
            }
            if (filtro.getSetor() != null && !filtro.getSetor().isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("setor")), filtro.getSetor().toLowerCase()));
            }
            if (filtro.getTipoEquipamento() != null) {
                predicates.add(cb.equal(root.get("tipoEquipamento"), filtro.getTipoEquipamento()));
            }
            if (filtro.getStatus() != null) {
                predicates.add(cb.equal(root.get("status"), filtro.getStatus()));
            }
            if (filtro.getAtivo() != null) {
                predicates.add(cb.equal(root.get("ativo"), filtro.getAtivo()));
            }
            if (filtro.getTerceirizado() != null) {
                predicates.add(cb.equal(root.get("terceirizado"), filtro.getTerceirizado()));
            }

            if (responsaveisPermitidos != null && !responsaveisPermitidos.isEmpty()) {
                predicates.add(root.get("responsavel").get("id").in(responsaveisPermitidos));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
