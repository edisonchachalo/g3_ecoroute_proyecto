package gestionIncidentes;

public class CategoriaIncidente {
    // Atributos
    private String id;
    private String nombre;
    private String descripcion;
    private int factorRetrasoMin;

    // Constructor vacío
    public CategoriaIncidente() {
    }

    // Constructor con parámetros
    public CategoriaIncidente(String id, String nombre, String descripcion, int factorRetrasoMin) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.factorRetrasoMin = factorRetrasoMin;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getFactorRetrasoMin() {
        return factorRetrasoMin;
    }

    public void setFactorRetrasoMin(int factorRetrasoMin) {
        this.factorRetrasoMin = factorRetrasoMin;
    }

    // Métodos adicionales
    public String mostrarInformacion() {
        return "CategoríaIncidente [ID=" + id + ", Nombre=" + nombre +
                ", Descripción=" + descripcion + ", FactorRetraso=" + factorRetrasoMin + " min]";
    }
}
