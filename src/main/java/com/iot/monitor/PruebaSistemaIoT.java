package com.iot.monitor;
public class PruebaSistemaIoT {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== INICIO PRUEBA SISTEMA IoT ===\n");
        GestorSensores gestor = GestorSensores.obtenerInstancia();
        NotificadorAlertas notificador = NotificadorAlertas.obtenerInstancia();
        notificador.registrarObservador(new NotificadorEmail());
        notificador.registrarObservador(new NotificadorDashboard());
        notificador.registrarObservador(new NotificadorSMS());
        notificador.registrarObservador(new RegistradorLogs());
        Sensor sensorTemperatura = new Sensor("TEMP-001","temperatura",25.0,"Sala de Máquinas A");
        Sensor sensorVibracion = new Sensor("VIB-001","vibracion",2.0,"Motor Principal");
        Sensor sensorEnergia = new Sensor("ENER-001","energia",800.0,"Subestación Eléctrica");
        gestor.registrarSensor(sensorTemperatura);
        gestor.registrarSensor(sensorVibracion);
        gestor.registrarSensor(sensorEnergia);
        System.out.println("\n=== 🔬 SIMULANDO LECTURAS DE SENSORES ===\n");
        gestor.actualizarValorSensor("TEMP-001",45.0);
        Thread.sleep(1000);
        gestor.actualizarValorSensor("TEMP-001",85.0);
        Thread.sleep(1000);
        gestor.actualizarValorSensor("VIB-001",6.5);
        Thread.sleep(1000);
        System.out.println("\n--- Cambio de Estrategia ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());
        gestor.actualizarValorSensor("VIB-001",3.5);
        System.out.println("\n--- Alto consumo energético ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisEnergia());
        gestor.actualizarValorSensor("ENER-001",1200.0);
        System.out.println("\n=== 📊 ESTADÍSTICAS FINALES ===");
        System.out.println("Sensores registrados: " + gestor.obtenerCantidadSensores());
        System.out.println("Observadores activos: " + notificador.obtenerCantidadObservadores());
        System.out.println("\n=== 🏁 FIN PRUEBA SISTEMA IoT ===");
    }
}
