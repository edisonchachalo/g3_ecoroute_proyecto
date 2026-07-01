package reportesEstadisticas;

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
}
