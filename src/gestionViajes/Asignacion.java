package gestionViajes;

import java.util.Date;
import gestionFlota.Vehiculo;

public class Asignacion {
    // Atributos
    private String id;
    private Date fechaAsignacion;
    private Viaje viaje;
    private Vehiculo vehiculo;

    // Constructor vacío
    public Asignacion() {
    }

    // Constructor con parámetros
    public Asignacion(String id, Date fechaAsignacion, Viaje viaje, Vehiculo vehiculo) {
        this.id = id;
        this.fechaAsignacion = fechaAsignacion;
        this.viaje = viaje;
        this.vehiculo = vehiculo;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(Date fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    // Métodos adicionales
    public boolean validarDisponibilidad() {
        return vehiculo != null && vehiculo.getEstado().equalsIgnoreCase("Disponible");
    }

    public void confirmarAsignacion() {
        if (validarDisponibilidad()) {
            vehiculo.cambiarEstado("En Ruta");
            viaje.setEstado("En Curso");
        }
    }

    public String mostrarInformacion() {
        return "Asignación [ID=" + id + ", Fecha=" + fechaAsignacion +
                ", Viaje=" + (viaje != null ? viaje.getId() : "N/A") +
                ", Vehículo=" + (vehiculo != null ? vehiculo.getPlaca() : "N/A") + "]";
    }
}
