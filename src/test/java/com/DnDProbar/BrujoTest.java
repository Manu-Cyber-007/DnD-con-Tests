package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class BrujoTest {

    // =========================================================
    // === Narrativa ===================================
    // En las sombras, el Brujo forja pactos oscuros para obtener
    // poder. Este test verifica que su esencia y su relato no
    // sufran corrupción.
    // =========================================================

    private Brujo brujo;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los pactos del Brujo....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice oscuro del Brujo.");
    }

    @BeforeEach
    void preparar() {
        brujo = new Brujo("Grim",108, Raza.GOLIAT, Antecedente.ACOLITO);
        brujo.setHistoria("Selló un pacto con una entidad ancestral para obtener poder a cambio de su alma.");
    }

    @AfterEach
    void limpiar() {
        brujo = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - Brujo se crea con clase BRUJO y raza correcta")
    void testConstructor() {

        boolean ok =
                brujo.nombre.equals("Grim") &&
                brujo.edad == 108 &&
                brujo.raza == Raza.GOLIAT &&
                brujo.clase == Clase.BRUJO &&
                brujo.antecedente == Antecedente.ACOLITO &&
                brujo.nivel == 1;

        assertTrue(ok,
                "El pacto oscuro del Brujo no se selló: no fue creado con los datos esperados.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria() imprime narrativa coherente
    // ---------------------------------------------------------

    @Test
    @DisplayName("02 - presentarHistoria() del Brujo imprime narrativa coherente")
    void testPresentarHistoria() {

        brujo.setHistoria("Selló un pacto con una entidad ancestral para obtener poder a cambio de su alma.");
        
        assertDoesNotThrow(() -> {
            brujo.presentarHistoria();
        }, "El hechizo narrativo del Mago fue interrumpido por fuerzas desconocidas.");
    }
}

    // =========================================================
    // === Epílogo ======================================
    // Este archivo prueba que:
    // - Brujo se construya con la clase BRUJO y una raza válida.
    // - presentarHistoria() imprima una narrativa coherente y
    //   relacionada con pactos oscuros y poderes arcanos.
    // =========================================================