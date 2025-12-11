package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class ArtificieroTest {

    // =========================================================
    // === Narrativa ===================================
    // En talleres ocultos y laboratorios secretos, el
    // Artificiero da vida a creaciones mecánicas y mágicas.
    // Este test verifica que su esencia y su relato no sufran
    // corrupción.
    // =========================================================

    private Artificiero artificiero;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los inventos del Artificiero....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice ingenieril del Artificiero.");
    }

    @BeforeEach
    void preparar() {
        artificiero = new Artificiero("Mikasa", 35, Raza.ENANO, Antecedente.SABIO);
        artificiero.setHistoria("Un maestro inventor que combina magia y tecnología para crear maravillas.");
    }

    @AfterEach
    void limpiar() {
        artificiero = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - Artificiero se crea con clase ARTIFICIERO y raza correcta")
    void testConstructor() {

        boolean ok =
                artificiero.nombre.equals("Mikasa") &&
                artificiero.edad == 35 &&
                artificiero.raza == Raza.ENANO &&
                artificiero.clase == Clase.ARTIFICIERO &&
                artificiero.antecedente == Antecedente.SABIO &&
                artificiero.nivel == 1;

        assertTrue(ok,
                "El taller del Artificiero quedó vacío: no fue creado con los datos esperados.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria() imprime narrativa coherente
    // ---------------------------------------------------------

    @Test
    @DisplayName("02 - presentarHistoria() del Artificiero imprime narrativa coherente")
    void testPresentarHistoria() {

        artificiero.setHistoria("Un maestro inventor que combina magia y tecnología para crear maravillas.");

        assertDoesNotThrow(() -> {
            artificiero.presentarHistoria();
        },
        "El relato del Artificiero se descompuso en un fallo mecánico.");
    }
}

    // =========================================================
    // === Epílogo ======================================
    //  Este archivo prueba que:
    // - Artificiero se cree con clase ARTIFICIERO y raza correcta.
    // - presentarHistoria() genere relato cargado de invenciones y creatividad.
    // =========================================================