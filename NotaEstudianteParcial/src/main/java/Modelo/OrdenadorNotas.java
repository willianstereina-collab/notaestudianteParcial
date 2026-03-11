/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author willi
 */
public class OrdenadorNotas {

    public static void ordenarPorDefinitiva(Estudiante[] estudiantes, int contador) {

        for (int i = 0; i < contador - 1; i++) {
            for (int j = 0; j < contador - 1 - i; j++) {

                if (estudiantes[j].calcularDefinitiva()
                        < estudiantes[j + 1].calcularDefinitiva()) {

                    Estudiante aux = estudiantes[j];
                    estudiantes[j] = estudiantes[j + 1];
                    estudiantes[j + 1] = aux;
                }
            }
        }
    }
}

