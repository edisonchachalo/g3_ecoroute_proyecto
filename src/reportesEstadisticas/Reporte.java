package reportesEstadisticas;

import gestionIncidentes.Incidente;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Reporte {
    // Atributos
    private String id;
    private String tipoReporte;
    private Date fechaGeneracion;
    private String contenido;
    private HistorialViajes historial;
    private List<Indicador> indicadores;

    private Date fechaInicio;
    private Date fechaFin;

    // Constructor vacío
    public Reporte() {
        this.indicadores = new ArrayList<>();
    }

    // Constructor con parámetros
    public Reporte(String id, String tipoReporte, Date fechaGeneracion,
                   String contenido, HistorialViajes historial) {
        this.id = id;
        this.tipoReporte = tipoReporte;
        this.fechaGeneracion = fechaGeneracion;
        this.contenido = contenido;
        this.historial = historial;
        this.indicadores = new ArrayList<>();
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public HistorialViajes getHistorial() {
        return historial;
    }

    public void setHistorial(HistorialViajes historial) {
        this.historial = historial;
    }

    public List<Indicador> getIndicadores() {
        return indicadores;
    }

    // Métodos adicionales
    public void agregarIndicador(Indicador indicador) {
        indicadores.add(indicador);
    }

    private List<Incidente> incidentes;

    public Reporte(String id, String tipoReporte, Date fechaInicio, Date fechaFin, List<Incidente> incidentes) {
        this.id = id;
        this.tipoReporte = tipoReporte;
        this.fechaGeneracion = new Date();
        this.contenido = "Incidentes registrados en el período";
        this.historial = null; // opcional si no usas viajes
        this.indicadores = new ArrayList<>();
        this.incidentes = incidentes;
    }

    public List<Incidente> getIncidentes() {
        return incidentes;
    }


    public String generarResumen() {
        return "Reporte [ID=" + id + ", Tipo=" + tipoReporte +
                ", Fecha=" + fechaGeneracion +
                ", TotalViajes=" + (historial != null ? historial.getViajes().size() : 0) +
                ", Indicadores=" + indicadores.size() + "]";
    }

    public String mostrarInformacion() {
        return "Reporte [ID=" + id + ", Tipo=" + tipoReporte +
                ", Fecha=" + fechaGeneracion +
                ", Contenido=" + contenido + "]";
    }

    public String getTipo() {
        return tipoReporte;
    }

    public Date getFechaInicio() {
        return historial != null ? historial.getFechaInicio() : null;
    }

    public Date getFechaFin() {
        return historial != null ? historial.getFechaFin() : null;
    }

}
