package reportesEstadisticas;

public class Indicador {
    // Atributos
    private String nombre;
    private double valor;
    private String periodo;

    // Constructor vacío
    public Indicador() {
    }

    // Constructor con parámetros
    public Indicador(String nombre, double valor, String periodo) {
        this.nombre = nombre;
        this.valor = valor;
        this.periodo = periodo;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    // Métodos adicionales
    public String mostrarInformacion() {
        return "Indicador [Nombre=" + nombre + ", Valor=" + valor +
                ", Periodo=" + periodo + "]";
    }

    public boolean esCritico(double umbral) {
        return valor >= umbral;
    }
}
