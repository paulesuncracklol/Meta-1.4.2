# SistemaMonitoreoIoT

Implementación en Java demostrando los patrones Singleton, Observer y Strategy para un sistema de monitoreo IoT.

## Estructura
- `src/main/java/com/iot/monitor/` : código fuente Java

## Cómo compilar y ejecutar
Desde la raíz del proyecto:

```bash
# Compilar
javac -d out $(find src/main/java -name "*.java")
# Ejecutar la prueba
java -cp out com.iot.monitor.PruebaSistemaIoT
```

## Subir a GitHub (comandos sugeridos)
```bash
cd /ruta/al/proyecto/IoT_Monitoring_System
git init
git add .
git commit -m "Implementación patrones Singleton/Observer/Strategy"
# Crea el repo en GitHub (o usa la web) y reemplaza URL
git remote add origin https://github.com/TU_USUARIO/NOMBRE_REPO.git
git branch -M main
git push -u origin main
```

## Contenido entregable
- Código fuente listo
- UML diagramas en `docs/UML_Diagrams.pdf`
