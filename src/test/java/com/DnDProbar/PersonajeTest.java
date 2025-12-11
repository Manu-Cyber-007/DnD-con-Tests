
package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("regression")
@Tag("narrative")
@Tag("model")
public class PersonajeTest {

    // =========================================================
    // === Narrativa ===================================
    // Aquí se evalúa al aventurero "estándar", aquel que no pertenece
    // ni a un linaje especial ni a una tradición esotérica. Es la base
    // pura del héroe independiente, moldeable, adaptable, indómito.
    // =========================================================

    private Personaje pj;

    @BeforeAll
    void iniciar() {
        System.out.println("== Preparando arena para las pruebas de Personaje ==");
    }

    @AfterAll
    void finalizar() {
        System.out.println("== Concluyendo la travesía de validación de Personaje ==");
    }

    @BeforeEach
    void preparar() {
       pj = new Personaje("Ghost", 28, Raza.TIEFLING, Clase.BRUJO, Antecedente.CRIMINAL);
        pj.setHistoria("Un caminante entre sombras que pactó con fuerzas prohibidas.");
    }

    @AfterEach
    void limpiar() {
        pj = null;
    }


    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente los atributos base
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - El constructor asigna correctamente los datos base del Personaje")
    void testConstructor() {

        boolean ok =
                pj.nombre.equals("Ghost") &&
                pj.edad == 28 &&
                pj.raza == Raza.TIEFLING &&
                pj.clase == Clase.BRUJO &&
                pj.antecedente == Antecedente.CRIMINAL &&
                pj.nivel == 1;

        assertTrue(ok,
                "El aventurero no fue moldeado correctamente: los datos base del Personaje no coinciden.");
    }


    // ---------------------------------------------------------
    // TEST 2: La historia se guarda bien y se mantiene íntegra
    // ---------------------------------------------------------

    @Test
    @DisplayName("02 - La historia se almacena y se recupera sin deformaciones")
    void testSetHistoria() {
        String lore = "Ghost vagó por las sombras hasta encontrar su propia luz.";
        pj.setHistoria(lore);

        assertTrue(pj.historia.equals(lore),
                "La historia del personaje se alteró en el vacío del destino.");
    }


    // ---------------------------------------------------------
    // TEST 3: presentarHistoria no lanza errores
    // ---------------------------------------------------------

    @Test
    @DisplayName("03 - presentarHistoria ejecuta sin arrojar excepciones")
    void testPresentarHistoria() {

        assertDoesNotThrow(
                () -> {
                    pj.setHistoria("Un guerrero sin pasado, pero con destino.");
                    pj.presentarHistoria();
                },
                "La narración del héroe fue interrumpida por fuerzas oscuras."
        );
    }

    
}


    // =========================================================
    // === Epílogo ======================================
    // Este archivo prueba que:
    // - El constructor asigne correctamente los atributos base del Personaje.
    // - setHistoria() almacene y recupere la historia sin alteraciones.
    // - presentarHistoria() se ejecute sin lanzar excepciones.
    // =========================================================
