package gestionFlota;

public class Vehiculo {
    // Atributos
    private String id;
    private String placa;
    private String modelo;
    private int capacidad;
    private String estado;

    // Constructor vacío
    public Vehiculo() {
    }

    // Constructor con parámetros
    public Vehiculo(String id, String placa, String modelo, int capacidad, String estado) {
        this.id = id;
        this.placa = placa;
        this.modelo = modelo;
        this.capacidad = capacidad;
        this.estado = estado;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Métodos adicionales
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public String mostrarInformacion() {
        return "Vehiculo [ID=" + id + ", Placa=" + placa + ", Modelo=" + modelo +
                ", Capacidad=" + capacidad + ", Estado=" + estado + "]";
    }

    // equals y hashCode (para comparar vehículos por ID)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Vehiculo)) return false;
        Vehiculo other = (Vehiculo) obj;
        return id != null && id.equals(other.getId());
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
