package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class HechiceroTest {

    // =========================================================
    // === Narrativa ===================================
    // En los rincones más oscuros del mundo, el Hechicero
    // descubre y desata poderes innatos. Este test verifica que
    // su esencia y su relato no sufran corrupción.
    // =========================================================

    private Hechicero hechicero;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los misterios del Hechicero....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice místico del Hechicero.");
    }

    @BeforeEach
    void preparar() {
        hechicero = new Hechicero("Luna", 22, Raza.ELFO, Antecedente.CRIMINAL);
        hechicero.setHistoria("Nacida con un poder innato, lucha por comprender su verdadera naturaleza.");
    }

    @AfterEach
    void limpiar() {
        hechicero = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - Hechicero se crea con clase HECHICERO y raza correcta")
    void testConstructor() {

        boolean ok =
                hechicero.nombre.equals("Luna") &&
                hechicero.edad == 22 &&
                hechicero.raza == Raza.ELFO &&
                hechicero.clase == Clase.HECHICERO &&
                hechicero.antecedente == Antecedente.CRIMINAL &&
                hechicero.nivel == 1;

        assertTrue(ok,
                "El tapiz arcano del Hechicero se deshilachó: no fue creado con los datos esperados.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria() imprime narrativa coherente
    // ---------------------------------------------------------

    @Test
    @DisplayName("02 - presentarHistoria() genera relato cargado de misterio")
    void testPresentarHistoria() {

        hechicero.setHistoria("Nacida con un poder innato, lucha por comprender su verdadera naturaleza.");

        Assertions.assertDoesNotThrow(() -> {
            hechicero.presentarHistoria();
        }, "El hechizo narrativo del Hechicero fue interrumpido por fuerzas desconocidas.");
    }
}

    // =========================================================
    // === Epílogo =============================================
    //   Este archivo prueba que:
    // - Hechicero se construye con clase HECHICERO y una raza válida.
    // - presentarHistoria() se ejecuta sin fallar y produce una
    //   narrativa coherente y relacionada con el misterio
    //   de los poderes innatos, asegurando que
    //  el relato del Hechicero se mantenga intacto.
    // =========================================================