/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author willi
 */

    import Modelo.Estudiante;
import Vista.VistaEstudiante;

public class ControladorEstudiante {

    private final VistaEstudiante vista;
    private Estudiante[] estudiantes;
    private int contador;

    public ControladorEstudiante(VistaEstudiante vista) {
        this.vista = vista;
    }

    public void iniciar() {

        int opcion;

        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {

                case 1 -> definirTamano();

                case 2 -> agregarEstudiante();

                case 3 -> mostrarEstudiantes();

                case 4 -> mostrarMayoresANota();

                case 5 -> incrementarDesarrollo();

                case 6 -> modificarNotaEstudiante();

                case 7 -> vista.mostrarMensaje("Saliendo...");

                default -> vista.mostrarMensaje("Opción inválida");
            }

        } while (opcion != 7);
    }

    private void definirTamano() {

        int cantidad = Integer.parseInt(vista.pedirCantidadTotal());
        estudiantes = new Estudiante[cantidad];
        contador = 0;

        vista.mostrarMensaje("Capacidad definida para " + cantidad + " estudiantes");
    }

    private void agregarEstudiante() {

        if (estudiantes == null) {
            vista.mostrarMensaje("Primero defina la cantidad");
            return;
        }

        if (contador < estudiantes.length) {

            int codigo = Integer.parseInt(vista.pedirCodigo());
            String nombre = vista.pedirNombre();
            double desarrollo = Double.parseDouble(vista.pedirDesarrollo());
            double matematica = Double.parseDouble(vista.pedirMatematica());

            estudiantes[contador] = new Estudiante(codigo, nombre, desarrollo, matematica);
            contador++;

            vista.mostrarMensaje("Estudiante agregado");
        }
    }

    private void mostrarEstudiantes() {

        if (contador == 0) {
            vista.mostrarMensaje("No hay estudiantes");
            return;
        }

        String lista = "";

        for (int i = 0; i < contador; i++) {
            lista += estudiantes[i].toString() + "\n";
        }

        vista.mostrarMensaje(lista);
    }

    private void mostrarMayoresANota() {

        double limite = Double.parseDouble(vista.pedirNotaLimite());
        String resultado = "";

        for (int i = 0; i < contador; i++) {

            if (estudiantes[i].calcularDefinitiva() > limite) {
                resultado += estudiantes[i].toString() + "\n";
            }
        }

        if (resultado.equals("")) {
            resultado = "No hay estudiantes mayores a la nota límite";
        }

        vista.mostrarMensaje(resultado);
    }

    private void incrementarDesarrollo() {

        double incremento = Double.parseDouble(vista.pedirIncremento());

        for (int i = 0; i < contador; i++) {
            estudiantes[i].incrementarDesarrollo(incremento);
        }

        vista.mostrarMensaje("Incremento aplicado");
    }

    private void modificarNotaEstudiante() {

        if (contador == 0) {
            vista.mostrarMensaje("No hay estudiantes registrados");
            return;
        }

        int codigo = Integer.parseInt(vista.pedirCodigo());

        for (int i = 0; i < contador; i++) {

            if (estudiantes[i].getCodigo() == codigo) {

                double nuevaNota = Double.parseDouble(vista.pedirDesarrollo());
                estudiantes[i].setDesarrollo(nuevaNota);

                vista.mostrarMensaje("Nota modificada correctamente");
                return;
            }
        }

        vista.mostrarMensaje("Estudiante no encontrado");
    }
}

