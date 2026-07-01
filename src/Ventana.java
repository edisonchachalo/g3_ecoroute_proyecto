import gestionFlota.Vehiculo;
import gestionIncidentes.CategoriaIncidente;
import gestionIncidentes.Incidente;
import gestionRutas.Mapa;
import gestionRutas.Ruta;
import gestionViajes.Viaje;
import reportesEstadisticas.Reporte;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class Ventana extends JFrame {

    private JPanel Ventana;
    private JTabbedPane tabbedPane1;
    private JButton btnAgregarFlota;
    private JList listFlota;
    private JTextField txtIdFlota;
    private JTextField txtPlacaFlota;
    private JTextField txtModeloFlota;
    private JTextField txtCapacidadFlota;
    private JList listRutas;
    private JTextArea textAreaRutas;
    private JButton btnAgregarRuta;
    private JButton btnMostrarMapa;
    private JTextField txtCiudadInicioRutas;
    private JTextField txtCiudadFinRutas;
    private JTextField txtDistanciaRutas;
    private JTextField txtTiempoRutas;
    private JComboBox cmbVehículoDisponibleViajes;
    private JList listViajes;
    private JButton btnRegistrarViaje;
    private JTextField txtHoraViajes;
    private JTextField txtMinutosViajes;
    private JTextField txtDíaViajes;
    private JTextField txtMesViajes;
    private JTextField txtAnioViajes;
    private JComboBox cmbOrigenViajes;
    private JComboBox cmbDestinoViajes;
    private JLabel labelIdViajes;
    private JTextField txtDescripcionIncidente;
    private JComboBox cmbCategoria;
    private JSpinner spnRetrasoIncidente;
    private JButton btnAgregarIncidente;
    private JTextField txtIdViajeIncidente;
    private JLabel labelIdIncidente;
    private JTextArea textAreaReportes;
    private JButton btnGenerarReporte;
    private JTextField txtInicioDiaReporte;
    private JTextField txtInicioMesReporte;
    private JTextField txtInicioAnioReporte;
    private JTextField txtFinDiaReporte;
    private JTextField txtFinMesReporte;
    private JTextField txtFinAnioReporte;
    private JLabel labelIdReporte;
    private JButton btnMantenimientoFlota;
    private JTextArea textAreaIncidente;

    // Listas internas
    private List<Vehiculo> flota = new ArrayList<>();
    private Mapa mapa = new Mapa(10);
    private List<Ruta> rutas = new ArrayList<>();
    private List<Viaje> viajes = new ArrayList<>();
    private List<Incidente> incidentes = new ArrayList<>();
    private List<Reporte> reportes = new ArrayList<>();
    private JList listIncidentes;


    public Ventana(){
        // Inicialización de listas
        flota = new ArrayList<>();

        // Acción del botón Agregar Vehículo
        btnAgregarFlota.addActionListener(e -> {
            try {
                String id = txtIdFlota.getText().trim();
                String placa = txtPlacaFlota.getText().trim();
                String modelo = txtModeloFlota.getText().trim();
                int capacidad = Integer.parseInt(txtCapacidadFlota.getText().trim());

                if (id.isEmpty() || placa.isEmpty() || modelo.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                    return;
                }

                Vehiculo nuevo = new Vehiculo(id, placa, modelo, capacidad, "Disponible");
                flota.add(nuevo);
                actualizarListaFlota();
                limpiarCamposFlota();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Capacidad debe ser un número entero.");
            }
        });

        // Acción del botón Mantenimiento
        btnMantenimientoFlota.addActionListener(e -> {
            int index = listFlota.getSelectedIndex();
            if (index >= 0) {
                Vehiculo seleccionado = flota.get(index);
                if (seleccionado.getEstado().equals("Disponible")) {
                    seleccionado.cambiarEstado("Mantenimiento");
                    JOptionPane.showMessageDialog(this, "Vehículo " + seleccionado.getPlaca() + " en mantenimiento.");
                } else {
                    JOptionPane.showMessageDialog(this, "Solo los vehículos disponibles pueden pasar a mantenimiento.");
                }
                actualizarListaFlota();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un vehículo de la lista.");
            }
        });

        // --- Rutas ---
        btnAgregarRuta.addActionListener(e -> {
            try {
                String inicio = txtCiudadInicioRutas.getText().trim();
                String fin = txtCiudadFinRutas.getText().trim();
                int distancia = Integer.parseInt(txtDistanciaRutas.getText().trim());
                int tiempo = Integer.parseInt(txtTiempoRutas.getText().trim());

                if (inicio.isEmpty() || fin.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Debe ingresar ciudad inicio y fin.");
                    return;
                }

                // Agregar nodos al grafo si no existen
                mapa.agregarNodo(inicio);
                mapa.agregarNodo(fin);

                // Crear conexión en la matriz de adyacencia
                mapa.agregarConexion(inicio, fin, distancia);

                // Crear objeto Ruta y añadirlo a la lista
                Ruta nuevaRuta = new Ruta("R" + (rutas.size() + 1), inicio, fin, distancia, tiempo);
                rutas.add(nuevaRuta);

                actualizarListaRutas();
                limpiarCamposRutas();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Distancia y tiempo deben ser números enteros.");
            }
        });

        btnMostrarMapa.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append("Nodos registrados: ").append(mapa.getNodos()).append("\n\n");
            sb.append("Matriz de Adyacencia:\n");

            List<String> nodos = mapa.getNodos();
            for (int i = 0; i < nodos.size(); i++) {
                for (int j = 0; j < nodos.size(); j++) {
                    sb.append(mapa.obtenerDistancia(nodos.get(i), nodos.get(j))).append("\t");
                }
                sb.append("\n");
            }

            textAreaRutas.setText(sb.toString());
        });

        // --- Viajes ---
        btnRegistrarViaje.addActionListener(e -> {
            try {
                // Generar ID automático
                String idViaje = "V" + (viajes.size() + 1);
                labelIdViajes.setText(idViaje);

                // Obtener origen y destino
                String origen = (String) cmbOrigenViajes.getSelectedItem();
                String destino = (String) cmbDestinoViajes.getSelectedItem();

                if (origen == null || destino == null || origen.equals(destino)) {
                    JOptionPane.showMessageDialog(this, "Debe seleccionar ciudades válidas.");
                    return;
                }

                // Buscar ruta existente
                Ruta rutaSeleccionada = rutas.stream()
                        .filter(r -> r.getOrigen().equals(origen) && r.getDestino().equals(destino))
                        .findFirst().orElse(null);

                if (rutaSeleccionada == null) {
                    JOptionPane.showMessageDialog(this, "No existe una ruta entre esas ciudades.");
                    return;
                }

                // Seleccionar vehículo disponible
                Vehiculo vehiculoSeleccionado = flota.stream()
                        .filter(v -> v.getEstado().equals("Disponible"))
                        .findFirst().orElse(null);

                if (vehiculoSeleccionado == null) {
                    JOptionPane.showMessageDialog(this, "No hay vehículos disponibles.");
                    return;
                }

                // Construir fecha/hora desde los JTextField
                int hora = Integer.parseInt(txtHoraViajes.getText().trim());
                int minutos = Integer.parseInt(txtMinutosViajes.getText().trim());
                int dia = Integer.parseInt(txtDíaViajes.getText().trim());
                int mes = Integer.parseInt(txtMesViajes.getText().trim()) - 1; // Java usa 0-11
                int anio = Integer.parseInt(txtAnioViajes.getText().trim());

                Calendar cal = Calendar.getInstance();
                cal.set(anio, mes, dia, hora, minutos);
                Date fechaSalida = cal.getTime();

                // Crear viaje y actualizar estado del vehículo
                Viaje nuevoViaje = new Viaje(idViaje, fechaSalida, "En Curso", rutaSeleccionada, vehiculoSeleccionado);
                viajes.add(nuevoViaje);
                vehiculoSeleccionado.cambiarEstado("En Ruta");

                actualizarListaViajes();
                actualizarComboVehiculos();

                JOptionPane.showMessageDialog(this, "Viaje registrado correctamente.");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Fecha y hora deben ser números válidos.");
            }
        });

        // --- Incidentes ---
        btnAgregarIncidente.addActionListener(e -> {
            try {
                // Generar ID automático
                String idIncidente = "I" + (incidentes.size() + 1);
                labelIdIncidente.setText(idIncidente);

                // Obtener datos del formulario
                String descripcion = txtDescripcionIncidente.getText().trim();
                String idViaje = txtIdViajeIncidente.getText().trim();
                String categoria = (String) cmbCategoria.getSelectedItem();
                int retraso = (int) spnRetrasoIncidente.getValue();

                if (descripcion.isEmpty() || idViaje.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Debe ingresar descripción e ID de viaje.");
                    return;
                }

                // Buscar viaje afectado
                Viaje viajeAfectado = viajes.stream()
                        .filter(v -> v.getId().equals(idViaje))
                        .findFirst().orElse(null);

                if (viajeAfectado == null) {
                    JOptionPane.showMessageDialog(this, "No existe un viaje con ese ID.");
                    return;
                }

                // Crear objeto Incidente
                CategoriaIncidente cat = new CategoriaIncidente("C" + (cmbCategoria.getSelectedIndex() + 1),
                        categoria, "Evento vial", retraso);

                Incidente nuevoIncidente = new Incidente(idIncidente, descripcion, new Date(), retraso, "Operador", cat);
                incidentes.add(nuevoIncidente);

                // Asociar incidente al viaje
                viajeAfectado.agregarIncidente(nuevoIncidente);

                actualizarListaIncidentes();
                mostrarViajesAfectados();

                JOptionPane.showMessageDialog(this, "Incidente registrado correctamente.");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al registrar incidente: " + ex.getMessage());
            }
        });

        // --- Reportes ---
        btnGenerarReporte.addActionListener(e -> {
            try {
                // Generar ID automático
                String idReporte = "R" + (reportes.size() + 1);
                labelIdReporte.setText(idReporte);

                // Obtener fechas de inicio y fin
                int diaInicio = Integer.parseInt(txtInicioDiaReporte.getText().trim());
                int mesInicio = Integer.parseInt(txtInicioMesReporte.getText().trim()) - 1; // Java usa 0-11
                int anioInicio = Integer.parseInt(txtInicioAnioReporte.getText().trim());

                int diaFin = Integer.parseInt(txtFinDiaReporte.getText().trim());
                int mesFin = Integer.parseInt(txtFinMesReporte.getText().trim()) - 1;
                int anioFin = Integer.parseInt(txtFinAnioReporte.getText().trim());

                Calendar calInicio = Calendar.getInstance();
                calInicio.set(anioInicio, mesInicio, diaInicio, 0, 0);
                Date fechaInicio = calInicio.getTime();

                Calendar calFin = Calendar.getInstance();
                calFin.set(anioFin, mesFin, diaFin, 23, 59);
                Date fechaFin = calFin.getTime();

                // Filtrar incidentes en el rango de fechas
                List<Incidente> incidentesEnRango = new ArrayList<>();
                for (Incidente inc : incidentes) {
                    if (!inc.getFecha().before(fechaInicio) && !inc.getFecha().after(fechaFin)) {
                        incidentesEnRango.add(inc);
                    }
                }

                // Crear reporte
                Reporte nuevoReporte = new Reporte(idReporte, "Incidentes en rango", fechaInicio, fechaFin, incidentesEnRango);
                reportes.add(nuevoReporte);

                // Mostrar en el área de texto
                StringBuilder sb = new StringBuilder();
                sb.append("Reporte ID: ").append(nuevoReporte.getId()).append("\n");
                sb.append("Período: ").append(fechaInicio).append(" - ").append(fechaFin).append("\n");
                sb.append("Incidentes registrados: ").append(incidentesEnRango.size()).append("\n\n");

                for (Incidente i : incidentesEnRango) {
                    sb.append("ID: ").append(i.getId())
                            .append(" | Descripción: ").append(i.getDescripcion())
                            .append(" | Categoría: ").append(i.getCategoria().getNombre())
                            .append(" | Retraso: ").append(i.getRetrasoMinutos()).append(" min\n");
                }

                textAreaReportes.setText(sb.toString());

                JOptionPane.showMessageDialog(this, "Reporte generado correctamente.");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Las fechas deben ser números válidos.");
            }
        });


        inicializarDatosQuemados();






    }

    private void actualizarListaFlota() {
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        for (Vehiculo v : flota) {
            modeloLista.addElement("ID: " + v.getId() +
                    " | Placa: " + v.getPlaca() +
                    " | Modelo: " + v.getModelo() +
                    " | Capacidad: " + v.getCapacidad() +
                    " | Estado: " + v.getEstado());
        }
        listFlota.setModel(modeloLista);
    }

    private void limpiarCamposFlota() {
        txtIdFlota.setText("");
        txtPlacaFlota.setText("");
        txtModeloFlota.setText("");
        txtCapacidadFlota.setText("");
    }

    private void actualizarListaRutas() {
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        for (Ruta r : rutas) {
            modeloLista.addElement("ID: " + r.getId() +
                    " | Origen: " + r.getOrigen() +
                    " | Destino: " + r.getDestino() +
                    " | Distancia: " + r.getDistanciaKm() + " km" +
                    " | Tiempo: " + r.getTiempoEstimadoMin() + " min");
        }
        listRutas.setModel(modeloLista);
    }

    private void limpiarCamposRutas() {
        txtCiudadInicioRutas.setText("");
        txtCiudadFinRutas.setText("");
        txtDistanciaRutas.setText("");
        txtTiempoRutas.setText("");
    }

    private void actualizarListaViajes() {
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        for (Viaje v : viajes) {
            modeloLista.addElement("ID: " + v.getId() +
                    " | Origen: " + v.getRuta().getOrigen() +
                    " | Destino: " + v.getRuta().getDestino() +
                    " | Vehículo: " + v.getVehiculo().getPlaca() +
                    " | Estado: " + v.getEstado() +
                    " | Fecha: " + v.getHoraSalida());
        }
        listViajes.setModel(modeloLista);
    }

    private void actualizarComboVehiculos() {
        cmbVehículoDisponibleViajes.removeAllItems();
        for (Vehiculo v : flota) {
            if (v.getEstado().equals("Disponible")) {
                cmbVehículoDisponibleViajes.addItem(v.getPlaca());
            }
        }
    }

    private void actualizarComboCiudades() {
        cmbOrigenViajes.removeAllItems();
        cmbDestinoViajes.removeAllItems();
        for (String ciudad : mapa.getNodos()) {
            cmbOrigenViajes.addItem(ciudad);
            cmbDestinoViajes.addItem(ciudad);
        }
    }

    private void actualizarListaIncidentes() {
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        for (Incidente i : incidentes) {
            modeloLista.addElement("ID: " + i.getId() +
                    " | Descripción: " + i.getDescripcion() +
                    " | Categoría: " + i.getCategoria().getNombre() +
                    " | Retraso: " + i.getRetrasoMinutos() + " min");
        }
        listIncidentes.setModel(modeloLista);
    }

    private void mostrarViajesAfectados() {
        StringBuilder sb = new StringBuilder("Viajes afectados:\n");
        for (Viaje v : viajes) {
            if (!v.getIncidentes().isEmpty()) {
                sb.append("Viaje ").append(v.getId())
                        .append(" | Origen: ").append(v.getRuta().getOrigen())
                        .append(" | Destino: ").append(v.getRuta().getDestino())
                        .append(" | Retraso total: ").append(v.getRetrasoTotal()).append(" min\n");
            }
        }
        textAreaIncidente.setText(sb.toString());
    }

    private void actualizarListaReportes() {
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        for (Reporte r : reportes) {
            modeloLista.addElement("ID: " + r.getId() +
                    " | Tipo: " + r.getTipo() +
                    " | Inicio: " + r.getFechaInicio() +
                    " | Fin: " + r.getFechaFin() +
                    " | Incidentes: " + r.getIncidentes().size());
        }
        // Si tienes un JList específico para reportes, lo actualizas aquí
    }

    private void inicializarDatosQuemados() {
        // --- Flota ---
        flota.add(new Vehiculo("F1", "ABC-123", "Toyota Hilux", 5, "Disponible"));
        flota.add(new Vehiculo("F2", "XYZ-987", "Chevrolet D-Max", 3, "Disponible"));
        flota.add(new Vehiculo("F3", "LMN-456", "Hyundai Tucson", 4, "Disponible"));
        actualizarListaFlota();

        // --- Rutas ---
        mapa.agregarNodo("Quito");
        mapa.agregarNodo("Guayaquil");
        mapa.agregarNodo("Cuenca");
        mapa.agregarNodo("Ambato");

        mapa.agregarConexion("Quito", "Guayaquil", 420);
        mapa.agregarConexion("Guayaquil", "Cuenca", 190);
        mapa.agregarConexion("Quito", "Ambato", 150);
        mapa.agregarConexion("Ambato", "Cuenca", 210);

        rutas.add(new Ruta("R1", "Quito", "Guayaquil", 420, 360));
        rutas.add(new Ruta("R2", "Guayaquil", "Cuenca", 190, 160));
        rutas.add(new Ruta("R3", "Quito", "Ambato", 150, 120));
        rutas.add(new Ruta("R4", "Ambato", "Cuenca", 210, 180));
        actualizarListaRutas();
        actualizarComboCiudades();

        // --- Viajes ---
        Calendar cal = Calendar.getInstance();
        cal.set(2026, Calendar.JULY, 1, 9, 30); // 1 Julio 2026, 09:30
        Date fechaSalida = cal.getTime();

        Viaje v1 = new Viaje("V1", fechaSalida, "En Curso", rutas.get(0), flota.get(0));
        viajes.add(v1);
        flota.get(0).cambiarEstado("En Ruta");
        actualizarListaViajes();
        actualizarComboVehiculos();

        // --- Incidentes ---
        CategoriaIncidente cat = new CategoriaIncidente("C1", "Accidente", "Choque leve", 15);
        Incidente inc1 = new Incidente("I1", "Accidente en la ruta", new Date(), 20, "Operador", cat);
        incidentes.add(inc1);
        viajes.get(0).agregarIncidente(inc1);
        actualizarListaIncidentes();
        mostrarViajesAfectados();

        // --- Reportes ---
        Calendar inicio = Calendar.getInstance();
        inicio.set(2026, Calendar.JUNE, 25);
        Calendar fin = Calendar.getInstance();
        fin.set(2026, Calendar.JULY, 2);

        Reporte rep1 = new Reporte("R1", "Incidentes en rango", inicio.getTime(), fin.getTime(), incidentes);
        reportes.add(rep1);
        textAreaReportes.setText(rep1.generarResumen());
    }


    public static void main(String[] args) {
        JFrame frame = new JFrame("SISTEMA ECOROUTE");
        frame.setContentPane(new Ventana().Ventana);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.pack();
        frame.setVisible(true);
    }
}
