/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Main;

/**
 *
 * @author willi
 */

import Controlador.ControladorEstudiante;
import Vista.VistaEstudiante;

public class NotaEstudianteParcial {

    public static void main(String[] args) {

        VistaEstudiante vista = new VistaEstudiante();
        ControladorEstudiante controlador = new ControladorEstudiante(vista);

        controlador.iniciar();
    }
}

