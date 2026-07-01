package gestionFlota;

import java.util.Date;

public class MantenimientoRecord {
    // Atributos
    private String id;
    private Date fechaInicio;
    private Date fechaFin;
    private String descripcion;
    private String tipo;
    private Vehiculo vehiculo;

    // Constructor vacío
    public MantenimientoRecord() {
    }

    // Constructor con parámetros
    public MantenimientoRecord(String id, Date fechaInicio, Date fechaFin,
                               String descripcion, String tipo, Vehiculo vehiculo) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.vehiculo = vehiculo;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    // Métodos adicionales
    public boolean estaActivo(Date fechaActual) {
        return (fechaInicio.before(fechaActual) || fechaInicio.equals(fechaActual))
                && (fechaFin == null || fechaFin.after(fechaActual));
    }

    public String mostrarInformacion() {
        return "Mantenimiento [ID=" + id + ", Tipo=" + tipo + ", Descripción=" + descripcion +
                ", Inicio=" + fechaInicio + ", Fin=" + fechaFin +
                ", Vehículo=" + (vehiculo != null ? vehiculo.getPlaca() : "N/A") + "]";
    }
}
