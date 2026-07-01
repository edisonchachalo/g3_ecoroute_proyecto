package reportesEstadisticas;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import gestionViajes.Viaje;

public class HistorialViajes {
    // Atributos
    private Date fechaInicio;
    private Date fechaFin;
    private List<Viaje> viajes;

    // Constructor vacío
    public HistorialViajes() {
        this.viajes = new ArrayList<>();
    }

    // Constructor con parámetros
    public HistorialViajes(Date fechaInicio, Date fechaFin) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.viajes = new ArrayList<>();
    }

    // Getters y Setters
    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public List<Viaje> getViajes() {
        return viajes;
    }

    // Métodos adicionales
    public void agregarViaje(Viaje viaje) {
        viajes.add(viaje);
    }

    public List<Viaje> obtenerViajesEnPeriodo() {
        List<Viaje> resultado = new ArrayList<>();
        for (Viaje v : viajes) {
            if (v.getHoraSalida().after(fechaInicio) && v.getHoraSalida().before(fechaFin)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public String mostrarInformacion() {
        return "HistorialViajes [Inicio=" + fechaInicio + ", Fin=" + fechaFin +
                ", TotalViajes=" + viajes.size() + "]";
    }
}
