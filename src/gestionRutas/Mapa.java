package gestionRutas;

import java.util.ArrayList;
import java.util.List;

public class Mapa {
    // Atributos
    private List<String> nodos;
    private int[][] matrizAdyacencia;

    // Constructor
    public Mapa(int capacidadMaxima) {
        this.nodos = new ArrayList<>();
        this.matrizAdyacencia = new int[capacidadMaxima][capacidadMaxima];
    }

    // Métodos principales
    public void agregarNodo(String ciudad) {
        if (!nodos.contains(ciudad)) {
            nodos.add(ciudad);
        }
    }

    public void agregarConexion(String ciudadInicio, String ciudadFin, int distanciaKm) {
        int i = nodos.indexOf(ciudadInicio);
        int j = nodos.indexOf(ciudadFin);

        if (i != -1 && j != -1) {
            matrizAdyacencia[i][j] = distanciaKm;
            matrizAdyacencia[j][i] = distanciaKm; // si es bidireccional
        }
    }

    public int obtenerDistancia(String ciudadInicio, String ciudadFin) {
        int i = nodos.indexOf(ciudadInicio);
        int j = nodos.indexOf(ciudadFin);

        if (i != -1 && j != -1) {
            return matrizAdyacencia[i][j];
        }
        return -1; // no existe conexión
    }

    public void mostrarMapa() {
        System.out.println("Nodos: " + nodos);
        System.out.println("Matriz de Adyacencia:");
        for (int i = 0; i < nodos.size(); i++) {
            for (int j = 0; j < nodos.size(); j++) {
                System.out.print(matrizAdyacencia[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Getter de nodos
    public List<String> getNodos() {
        return nodos;
    }
}
