package com.iot.monitor;
import java.util.*;
public class NotificadorAlertas implements SujetoAlerta {
    private static NotificadorAlertas instancia;
    private List<ObservadorAlerta> observadores;
    private EstrategiaAnalisis estrategia;
    private NotificadorAlertas(){
        this.observadores = new ArrayList<>();
        this.estrategia = new EstrategiaAnalisisBasica();
        System.out.println("🔔 Notificador de Alertas inicializado");
    }
    public static NotificadorAlertas obtenerInstancia(){
        if (instancia == null) {
            synchronized(NotificadorAlertas.class){
                if (instancia == null) instancia = new NotificadorAlertas();
            }
        }
        return instancia;
    }
    public void verificarYNotificar(Sensor sensor){
        Alerta alerta = estrategia.analizar(sensor);
        if (alerta != null) notificarObservadores(alerta);
    }
    @Override
    public void registrarObservador(ObservadorAlerta observador){
        if (!observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("👀 Observador registrado: " + observador.obtenerTipoObservador());
        }
    }
    @Override
    public void eliminarObservador(ObservadorAlerta observador){
        observadores.remove(observador);
        System.out.println("👋 Observador eliminado: " + observador.obtenerTipoObservador());
    }
    @Override
    public void notificarObservadores(Alerta alerta){
        System.out.println("\n🚨 Notificando " + observadores.size() + " observadores...");
        for (ObservadorAlerta obs : observadores) obs.actualizar(alerta);
    }
    public void establecerEstrategiaAnalisis(EstrategiaAnalisis estrategia){
        this.estrategia = estrategia;
        System.out.println("🔄 Estrategia de análisis cambiada: " + estrategia.getClass().getSimpleName());
    }
    public List<ObservadorAlerta> obtenerObservadores(){ return new ArrayList<>(observadores); }
    public int obtenerCantidadObservadores(){ return observadores.size(); }
}
