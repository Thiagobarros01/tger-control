package br.com.tgercontrol.infra.auditoria;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class EntidadeAuditavel {

    @CreatedDate
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private OffsetDateTime dataCriacao;

    @LastModifiedDate
    @Column(name = "data_atualizacao")
    private OffsetDateTime dataAtualizacao;

    @CreatedBy
    @Column(name = "usuario_criacao", length = 120, updatable = false)
    private String usuarioCriacao;

    @LastModifiedBy
    @Column(name = "usuario_atualizacao", length = 120)
    private String usuarioAtualizacao;
}
