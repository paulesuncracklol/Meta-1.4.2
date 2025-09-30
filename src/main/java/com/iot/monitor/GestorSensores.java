package com.iot.monitor;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
public class GestorSensores {
    private static GestorSensores instancia;
    private Map<String, Sensor> sensores;
    private GestorSensores(){ this.sensores = new ConcurrentHashMap<>(); System.out.println("🔧 Gestor de Sensores inicializado"); }
    public static GestorSensores obtenerInstancia(){
        if (instancia == null) {
            synchronized(GestorSensores.class){
                if (instancia == null) instancia = new GestorSensores();
            }
        }
        return instancia;
    }
    public void registrarSensor(Sensor sensor){
        sensores.put(sensor.getId(), sensor);
        System.out.println("✅ Sensor registrado: " + sensor.getId() + " en " + sensor.getUbicacion());
    }
    public void actualizarValorSensor(String idSensor, double nuevoValor){
        Sensor sensor = sensores.get(idSensor);
        if (sensor != null){
            sensor.setValor(nuevoValor);
            sensor.setUltimaActualizacion(new Date());
            System.out.println("📊 Sensor " + idSensor + " actualizado: " + nuevoValor);
            NotificadorAlertas.obtenerInstancia().verificarYNotificar(sensor);
        } else { System.out.println("❌ Sensor no encontrado: " + idSensor); }
    }
    public Sensor obtenerSensor(String idSensor){ return sensores.get(idSensor); }
    public void eliminarSensor(String idSensor){ sensores.remove(idSensor); System.out.println("🗑 Sensor eliminado: " + idSensor); }
    public List<Sensor> obtenerTodosSensores(){ return new ArrayList<>(sensores.values()); }
    public int obtenerCantidadSensores(){ return sensores.size(); }
    // New required method: obtenerSensoresPorTipo
    public List<Sensor> obtenerSensoresPorTipo(String tipo){
        List<Sensor> res = new ArrayList<>();
        for (Sensor s : sensores.values()) if (tipo.equals(s.getTipo())) res.add(s);
        return res;
    }
    // New required method: obtenerEstadisticas (simple summary)
    public Map<String, Object> obtenerEstadisticas(){
        Map<String,Object> stats = new HashMap<>();
        stats.put("total", obtenerCantidadSensores());
        Map<String,Integer> porTipo = new HashMap<>();
        for (Sensor s : sensores.values()){
            porTipo.put(s.getTipo(), porTipo.getOrDefault(s.getTipo(),0)+1);
        }
        stats.put("porTipo", porTipo);
        return stats;
    }
}
