package gestionIncidentes;

import java.util.Date;

public class Incidente {
    // Atributos
    private String id;
    private String descripcion;
    private Date fechaHora;
    private int retrasoEstimadoMin;
    private String reportadoPor;
    private CategoriaIncidente categoria;

    // Constructor vacío
    public Incidente() {
    }

    // Constructor con parámetros
    public Incidente(String id, String descripcion, Date fechaHora,
                     int retrasoEstimadoMin, String reportadoPor, CategoriaIncidente categoria) {
        this.id = id;
        this.descripcion = descripcion;
        this.fechaHora = fechaHora;
        this.retrasoEstimadoMin = retrasoEstimadoMin;
        this.reportadoPor = reportadoPor;
        this.categoria = categoria;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getRetrasoEstimadoMin() {
        return retrasoEstimadoMin;
    }

    public void setRetrasoEstimadoMin(int retrasoEstimadoMin) {
        this.retrasoEstimadoMin = retrasoEstimadoMin;
    }

    public String getReportadoPor() {
        return reportadoPor;
    }

    public void setReportadoPor(String reportadoPor) {
        this.reportadoPor = reportadoPor;
    }

    public CategoriaIncidente getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaIncidente categoria) {
        this.categoria = categoria;
    }

    // Métodos adicionales

    public int calcularRetrasoTotal() {
        return retrasoEstimadoMin + (categoria != null ? categoria.getFactorRetrasoMin() : 0);
    }

    public String resumen() {
        return "Incidente " + id + " (" + categoria.getNombre() + ") - Retraso: " + calcularRetrasoTotal() + " min";
    }


    public String mostrarInformacion() {
        return "Incidente [ID=" + id + ", Descripción=" + descripcion +
                ", FechaHora=" + fechaHora + ", Retraso=" + calcularRetrasoTotal() + " min" +
                ", ReportadoPor=" + reportadoPor +
                ", Categoría=" + (categoria != null ? categoria.getNombre() : "N/A") + "]";
    }
    public Date getFecha() {
        return fechaHora;
    }


    public String getRetrasoMinutos() {
        return String.valueOf(calcularRetrasoTotal());
    }
}
