package com.example.challengeclientes.dominio;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntidadAuditable {
  @CreatedDate
  @Column(name = "creado_en", updatable = false)
  private LocalDateTime creadoEn;
  @LastModifiedDate
  @Column(name = "actualizado_en")
  private LocalDateTime actualizadoEn;
  @CreatedBy
  @Column(name = "creado_por", updatable = false)
  private String creadoPor;
  @LastModifiedBy
  @Column(name = "actualizado_por")
  private String actualizadoPor;

  public LocalDateTime getCreadoEn() { return creadoEn; }

  public void setCreadoEn(LocalDateTime creadoEn) { this.creadoEn = creadoEn; }

  public LocalDateTime getActualizadoEn() { return actualizadoEn; }

  public void setActualizadoEn(LocalDateTime actualizadoEn) { this.actualizadoEn = actualizadoEn; }

  public String getCreadoPor() { return creadoPor; }

  public void setCreadoPor(String creadoPor) { this.creadoPor = creadoPor; }

  public String getActualizadoPor() { return actualizadoPor; }

  public void setActualizadoPor(String actualizadoPor) { this.actualizadoPor = actualizadoPor; }
}
