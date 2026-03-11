/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import java.util.Scanner;

public class VistaEstudiante {

    private final Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {

        System.out.println("MENU PRINCIPAL");
        System.out.println("1. Definir cantidad de estudiantes");
        System.out.println("2. Agregar estudiante");
        System.out.println("3. Listar estudiantes");
        System.out.println("4. Mostrar mayores a nota límite");
        System.out.println("5. Incrementar nota desarrollo");
        System.out.println("6. Modificar nota de estudiante");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");

        return scanner.nextInt();
    }

    public String pedirCantidadTotal() {
        System.out.print("¿Cuántos estudiantes manejará el sistema?: ");
        return scanner.next();
    }

    public String pedirCodigo() {
        System.out.print("Ingrese el código del estudiante: ");
        return scanner.next();
    }

    public String pedirNombre() {
        System.out.print("Ingrese el nombre: ");
        return scanner.next();
    }

    public String pedirDesarrollo() {
        System.out.print("Ingrese nota de Desarrollo: ");
        return scanner.next();
    }

    public String pedirMatematica() {
        System.out.print("Ingrese nota de Matemática: ");
        return scanner.next();
    }

    public String pedirNotaLimite() {
        System.out.print("Ingrese nota límite: ");
        return scanner.next();
    }

    public String pedirIncremento() {
        System.out.print("Ingrese incremento (0.0 - 0.5): ");
        return scanner.next();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}