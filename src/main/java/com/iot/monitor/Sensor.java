package com.iot.monitor;
import java.util.Date;
public class Sensor {
    private String id;
    private String tipo;
    private double valor;
    private String ubicacion;
    private Date ultimaActualizacion;
    public Sensor(String id, String tipo, double valor, String ubicacion) {
        this.id = id; this.tipo = tipo; this.valor = valor; this.ubicacion = ubicacion;
        this.ultimaActualizacion = new Date();
    }
    public String getId(){return id;}
    public String getTipo(){return tipo;}
    public double getValor(){return valor;}
    public void setValor(double valor){this.valor = valor; this.ultimaActualizacion = new java.util.Date();}
    public String getUbicacion(){return ubicacion;}
    public java.util.Date getUltimaActualizacion(){return ultimaActualizacion;}
    public void setUltimaActualizacion(java.util.Date fecha){this.ultimaActualizacion = fecha;}
}
