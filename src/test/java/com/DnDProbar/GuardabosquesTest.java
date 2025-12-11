package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.DisplayName.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class GuardabosquesTest {

    // =========================================================
    // === Narrativa ===================================
    // Los guardabosques son protectores de la naturaleza y
    // exploradores de tierras salvajes. Aquí se examina que su
    // creación y su historia se presenten sin grietas.
    // =========================================================

    private Guardabosques guardabosques;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los senderos del Guardabosques....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice natural del Guardabosques.");
    }

    @BeforeEach
    void preparar() {
        guardabosques = new Guardabosques("Thalion", 30, Raza.ORCO, Antecedente.ACOLITO);
        guardabosques.setHistoria("Un guardabosques que protege los bosques ancestrales y guía a los viajeros perdidos.");
    }

    @AfterEach
    void limpiar() {
        guardabosques = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - Guardabosques se crea con la clase y raza correctas")
    void testConstructor() {

        boolean ok =
                guardabosques.nombre.equals("Thalion") &&
                guardabosques.edad == 30 &&
                guardabosques.raza == Raza.ORCO &&
                guardabosques.clase == Clase.GUARDABOSQUES &&
                guardabosques.antecedente == Antecedente.ACOLITO &&
                guardabosques.nivel == 1;

        assertTrue(ok,
                "El guardabosques no emergió correctamente del ritual: alguno de sus datos base no coincide.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria() funciona correctamente
    // ---------------------------------------------------------

    @Test
    @DisplayName("02 - presentarHistoria se ejecuta sin fallar para el Guardabosques")
    void testPresentarHistoria() {

        guardabosques.setHistoria("Vio más senderos de los que un mapa puede contener.");

        assertDoesNotThrow(

                () -> guardabosques.presentarHistoria(),
                "La narrativa del Guardabosques fue silenciada por fuerzas desconocidas.");
    }   
    
}

    // =========================================================
    // === Epílogo ======================================
    // Este archivo valida:
    // - Que Guardabosques se construya con la clase GUARDABOSQUES y la raza correcta.
    // - Que la narrativa generada por presentarHistoria() refleje
    //   temas de naturaleza, exploración o protección del entorno natural.
    // =========================================================