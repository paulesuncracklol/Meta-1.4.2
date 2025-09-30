package com.iot.monitor;
public interface ObservadorAlerta {
    void actualizar(Alerta alerta);
    String obtenerTipoObservador();
}
