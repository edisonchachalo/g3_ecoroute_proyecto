package gestionViajes;

import java.util.Date;

public class PlanificacionViaje {
    // Atributos
    private String id;
    private Date fechaProgramada;
    private String creador;
    private Viaje viaje;

    // Constructor vacío
    public PlanificacionViaje() {
    }

    // Constructor con parámetros
    public PlanificacionViaje(String id, Date fechaProgramada, String creador, Viaje viaje) {
        this.id = id;
        this.fechaProgramada = fechaProgramada;
        this.creador = creador;
        this.viaje = viaje;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(Date fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public String getCreador() {
        return creador;
    }

    public void setCreador(String creador) {
        this.creador = creador;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }

    // Métodos adicionales
    public boolean esProximo(Date fechaActual) {
        return fechaProgramada.after(fechaActual);
    }

    public String mostrarInformacion() {
        return "Planificación [ID=" + id + ", Fecha=" + fechaProgramada +
                ", Creador=" + creador +
                ", Viaje=" + (viaje != null ? viaje.getId() : "N/A") + "]";
    }
}
