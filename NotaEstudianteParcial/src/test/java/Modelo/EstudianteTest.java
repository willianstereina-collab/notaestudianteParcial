/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author willi
 */
public class EstudianteTest {
    
    public EstudianteTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getCodigo method, of class Estudiante.
     */
    @Test
    void testConstructorYGetters() {
        Estudiante e = new Estudiante(21001, "Willian", 4.0, 3.0);

        assertEquals(21001, e.getCodigo());
        assertEquals("Willian", e.getNombre());
        assertEquals(4.0, e.getDesarrollo());
        assertEquals(3.0, e.getMatematica());
    }

    @Test
    void testCalcularDefinitiva() {
        Estudiante e = new Estudiante(21001, "Ana", 5.0, 3.0);

        double definitiva = e.calcularDefinitiva();

        assertEquals((5.0 * 0.55) + (3.0 * 0.45), definitiva);
    }

    @Test
    void testAprueba() {
        Estudiante e = new Estudiante(21001, "Luis", 4.0, 4.0);

        assertEquals("SI APRUEBA", e.aprobar());
    }

    @Test
    void testNoAprueba() {
        Estudiante e = new Estudiante(21001, "Carlos", 2.0, 2.0);

        assertEquals("NO APRUEBA", e.aprobar());
    }

    @Test
    void testIncrementoValido() {
        Estudiante e = new Estudiante(21001, "Laura", 4.0, 3.0);

        e.incrementarDesarrollo(0.5);

        assertEquals(4.5, e.getDesarrollo());
    }

    @Test
    void testIncrementoExcedeCinco() {
        Estudiante e = new Estudiante(21001, "Pedro", 4.8, 3.0);

        e.incrementarDesarrollo(0.5);

        assertEquals(5.0, e.getDesarrollo());
    }

    @Test
    void testIncrementoInvalido() {
        Estudiante e = new Estudiante(21001, "Mario", 4.0, 3.0);

        e.incrementarDesarrollo(1.0); // fuera de rango

        assertEquals(4.0, e.getDesarrollo());
    }

    @Test
    void testSetterDesarrollo() {
        Estudiante e = new Estudiante(21001, "Sofia", 3.0, 3.0);

        e.setDesarrollo(4.2);

        assertEquals(4.2, e.getDesarrollo());
    }

    @Test
    void testSetterMatematica() {
        Estudiante e = new Estudiante(21001, "Sofia", 3.0, 3.0);

        e.setMatematica(4.7);

        assertEquals(4.7, e.getMatematica());
    }

    @Test
    void testCodigoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Estudiante(20000, "Error", 3.0, 3.0);
        });
    }
}
