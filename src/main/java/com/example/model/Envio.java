package com.example.model;

public class Envio {
  public String id, cliente, direccion, estado;

  public Envio() {}

  public Envio(String id, String cliente, String direccion, String estado) {
    this.id = id; 
    this.cliente = cliente; 
    this.direccion = direccion; 
    this.estado = estado;
  }
}
