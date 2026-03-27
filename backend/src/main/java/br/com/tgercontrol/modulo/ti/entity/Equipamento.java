package br.com.tgercontrol.modulo.ti.entity;

import br.com.tgercontrol.infra.auditoria.EntidadeAuditavel;
import br.com.tgercontrol.modulo.configuracao.entity.Usuario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "equipamento")
public class Equipamento extends EntidadeAuditavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "descricao", nullable = false, length = 200)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_equipamento", nullable = false, length = 30)
    private TipoEquipamento tipoEquipamento;

    @Column(name = "setor", length = 100)
    private String setor;

    @ManyToOne
    @JoinColumn(name = "responsavel_id")
    private Usuario responsavel;

    @Column(name = "ip", length = 50)
    private String ip;

    @Column(name = "ativo", nullable = false)
    private boolean ativo = true;

    @Column(name = "terceirizado", nullable = false)
    private boolean terceirizado = false;

    @Column(name = "imei", length = 50)
    private String imei;

    @Column(name = "ram", length = 50)
    private String ram;

    @Column(name = "memoria_interna", length = 50)
    private String memoriaInterna;

    @Column(name = "adicionais", length = 500)
    private String adicionais;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private StatusEquipamento status;

    @Column(name = "valor", precision = 12, scale = 2)
    private BigDecimal valor;
}
