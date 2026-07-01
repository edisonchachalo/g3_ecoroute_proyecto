package gestionViajes;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import gestionRutas.Ruta;
import gestionFlota.Vehiculo;
import gestionIncidentes.Incidente;

public class Viaje {
    // Atributos
    private String id;
    private Date horaSalida;
    private String estado;
    private Ruta ruta;
    private Vehiculo vehiculo;
    private List<Incidente> incidentes;
    private int tiempoEstimadoRealMin;

    // Constructor vacío
    public Viaje() {
        this.incidentes = new ArrayList<>();
    }

    // Constructor con parámetros
    public Viaje(String id, Date horaSalida, String estado, Ruta ruta, Vehiculo vehiculo) {
        this.id = id;
        this.horaSalida = horaSalida;
        this.estado = estado;
        this.ruta = ruta;
        this.vehiculo = vehiculo;
        this.incidentes = new ArrayList<>();
        this.tiempoEstimadoRealMin = ruta != null ? ruta.getTiempoEstimadoMin() : 0;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(Date horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Ruta getRuta() {
        return ruta;
    }

    public void setRuta(Ruta ruta) {
        this.ruta = ruta;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public List<Incidente> getIncidentes() {
        return incidentes;
    }

    public int getTiempoEstimadoRealMin() {
        return tiempoEstimadoRealMin;
    }

    public void setTiempoEstimadoRealMin(int tiempoEstimadoRealMin) {
        this.tiempoEstimadoRealMin = tiempoEstimadoRealMin;
    }

    // Métodos adicionales
    public void agregarIncidente(Incidente incidente) {
        incidentes.add(incidente);
        tiempoEstimadoRealMin += incidente.getRetrasoEstimadoMin();
    }

    public int getRetrasoTotal() {
        int total = 0;
        for (Incidente inc : incidentes) {
            total += inc.calcularRetrasoTotal();
        }
        return total;
    }


    public String mostrarInformacion() {
        return "Viaje [ID=" + id + ", Estado=" + estado + ", HoraSalida=" + horaSalida +
                ", Ruta=" + (ruta != null ? ruta.getOrigen() + " -> " + ruta.getDestino() : "N/A") +
                ", Vehiculo=" + (vehiculo != null ? vehiculo.getPlaca() : "N/A") +
                ", TiempoReal=" + tiempoEstimadoRealMin + " min, Incidentes=" + incidentes.size() + "]";
    }
}
