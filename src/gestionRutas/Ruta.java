package gestionRutas;

import java.util.ArrayList;
import java.util.List;

public class Ruta {
    // Atributos
    private String id;
    private String origen;
    private String destino;
    private double distanciaKm;
    private int tiempoEstimadoMin;
    private List<Tramo> tramos;

    // Constructor vacío
    public Ruta() {
        this.tramos = new ArrayList<>();
    }

    // Constructor con parámetros
    public Ruta(String id, String origen, String destino, double distanciaKm, int tiempoEstimadoMin) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.distanciaKm = distanciaKm;
        this.tiempoEstimadoMin = tiempoEstimadoMin;
        this.tramos = new ArrayList<>();
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public int getTiempoEstimadoMin() {
        return tiempoEstimadoMin;
    }

    public void setTiempoEstimadoMin(int tiempoEstimadoMin) {
        this.tiempoEstimadoMin = tiempoEstimadoMin;
    }

    public List<Tramo> getTramos() {
        return tramos;
    }

    // Métodos adicionales
    public void agregarTramo(Tramo tramo) {
        tramos.add(tramo);
        distanciaKm += tramo.getKm();
        tiempoEstimadoMin += tramo.getTiempoMin();
    }

    public String mostrarInformacion() {
        return "Ruta [ID=" + id + ", Origen=" + origen + ", Destino=" + destino +
                ", Distancia=" + distanciaKm + " km, Tiempo=" + tiempoEstimadoMin + " min, Tramos=" + tramos.size() + "]";
    }
}
