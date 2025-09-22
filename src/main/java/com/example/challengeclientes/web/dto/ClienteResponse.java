package com.example.challengeclientes.web.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ClienteResponse {
  private Long id;
  private String nombre;
  private String apellido;
  private Integer edad;
  private LocalDate fechaNacimiento;
  private LocalDate fechaEstimadaEvento;
  private LocalDateTime creadoEn;
  private LocalDateTime actualizadoEn;
  private String creadoPor;
  private String actualizadoPor;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public String getApellido() { return apellido; }
  public void setApellido(String apellido) { this.apellido = apellido; }
  public Integer getEdad() { return edad; }
  public void setEdad(Integer edad) { this.edad = edad; }
  public LocalDate getFechaNacimiento() { return fechaNacimiento; }
  public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
  public LocalDate getFechaEstimadaEvento() { return fechaEstimadaEvento; }
  public void setFechaEstimadaEvento(LocalDate fechaEstimadaEvento) { this.fechaEstimadaEvento = fechaEstimadaEvento; }
  public LocalDateTime getCreadoEn() { return creadoEn; }
  public void setCreadoEn(LocalDateTime creadoEn) { this.creadoEn = creadoEn; }
  public LocalDateTime getActualizadoEn() { return actualizadoEn; }
  public void setActualizadoEn(LocalDateTime actualizadoEn) { this.actualizadoEn = actualizadoEn; }
  public String getCreadoPor() { return creadoPor; }
  public void setCreadoPor(String creadoPor) { this.creadoPor = creadoPor; }
  public String getActualizadoPor() { return actualizadoPor; }
  public void setActualizadoPor(String actualizadoPor) { this.actualizadoPor = actualizadoPor; }
}
