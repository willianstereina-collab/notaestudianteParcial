/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author willi
 */
public class Estudiante {

    private int codigo;
    private String nombre;
    private double desarrollo;
    private double matematica;

    public Estudiante(int codigo, String nombre, double desarrollo, double matematica) {

        if (codigo <= 21000) {
            throw new IllegalArgumentException("El código debe ser mayor a 21000");
        }

        this.codigo = codigo;
        this.nombre = nombre;
        this.desarrollo = desarrollo;
        this.matematica = matematica;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getDesarrollo() {
        return desarrollo;
    }

    public double getMatematica() {
        return matematica;
    }

    public void setDesarrollo(double desarrollo) {
        this.desarrollo = desarrollo;
    }

    public void setMatematica(double matematica) {
        this.matematica = matematica;
    }

    public double calcularDefinitiva() {
        return (desarrollo * 0.55) + (matematica * 0.45);
    }

    public String aprobar() {
        return calcularDefinitiva() >= 3.5 ? "SI APRUEBA" : "NO APRUEBA";
    }

    public void incrementarDesarrollo(double incremento) {

        if (incremento < 0.0 || incremento > 0.5) {
            return;
        }

        if (desarrollo + incremento > 5.0) {
            desarrollo = 5.0;
        } else {
            desarrollo += incremento;
        }
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
               ", Nombre: " + nombre +
               ", Definitiva: " + calcularDefinitiva() +
               ", Estado: " + aprobar();
    }
}

