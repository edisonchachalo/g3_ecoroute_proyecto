package gestionRutas;

public class Tramo {
    // Atributos
    private String id;
    private String ciudadInicio;
    private String ciudadFin;
    private double km;
    private int tiempoMin;

    // Constructor vacío
    public Tramo() {
    }

    // Constructor con parámetros
    public Tramo(String id, String ciudadInicio, String ciudadFin, double km, int tiempoMin) {
        this.id = id;
        this.ciudadInicio = ciudadInicio;
        this.ciudadFin = ciudadFin;
        this.km = km;
        this.tiempoMin = tiempoMin;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCiudadInicio() {
        return ciudadInicio;
    }

    public void setCiudadInicio(String ciudadInicio) {
        this.ciudadInicio = ciudadInicio;
    }

    public String getCiudadFin() {
        return ciudadFin;
    }

    public void setCiudadFin(String ciudadFin) {
        this.ciudadFin = ciudadFin;
    }

    public double getKm() {
        return km;
    }

    public void setKm(double km) {
        this.km = km;
    }

    public int getTiempoMin() {
        return tiempoMin;
    }

    public void setTiempoMin(int tiempoMin) {
        this.tiempoMin = tiempoMin;
    }

    // Métodos adicionales
    public String mostrarInformacion() {
        return "Tramo [ID=" + id + ", Inicio=" + ciudadInicio + ", Fin=" + ciudadFin +
                ", Distancia=" + km + " km, Tiempo=" + tiempoMin + " min]";
    }
}
