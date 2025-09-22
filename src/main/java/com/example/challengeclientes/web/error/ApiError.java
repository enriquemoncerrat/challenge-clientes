package com.example.challengeclientes.web.error;

import java.time.OffsetDateTime;

public class ApiError {
  private String mensaje;
  private String ruta;
  private int estado;
  private OffsetDateTime momento;

  public ApiError() {}
  public ApiError(String mensaje, String ruta, int estado, OffsetDateTime momento) {
    this.mensaje = mensaje;
    this.ruta = ruta;
    this.estado = estado;
    this.momento = momento;
  }
  public String getMensaje() { return mensaje; }
  public void setMensaje(String mensaje) { this.mensaje = mensaje; }
  public String getRuta() { return ruta; }
  public void setRuta(String ruta) { this.ruta = ruta; }
  public int getEstado() { return estado; }
  public void setEstado(int estado) { this.estado = estado; }
  public OffsetDateTime getMomento() { return momento; }
  public void setMomento(OffsetDateTime momento) { this.momento = momento; }
}
