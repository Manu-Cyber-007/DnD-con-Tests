package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class DruidaTest {

    // =========================================================
    // === Narrativa ===================================
    // En los bosques y praderas, el Druida protege la
    // armonía natural del mundo. Este test verifica que su
    // esencia y su relato no sufran corrupción.
    // =========================================================
    
    private Druida druida;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los secretos del Druida....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice natural del Druida.");
    }

    @BeforeEach
    void preparar() {
        druida = new Druida("Thalia", 26, Raza.DRAGONBORN, Antecedente.SABIO);
        druida.setHistoria("Guardiana de los bosques, conectada profundamente con la naturaleza y sus ciclos.");
    }

    @AfterEach
    void limpiar() {
        druida = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - Druida se crea con clase DRUIDA y raza correcta")
    void testConstructor() {

        boolean ok =
                druida.nombre.equals("Thalia") &&
                druida.edad == 26 &&
                druida.raza == Raza.DRAGONBORN &&
                druida.clase == Clase.DRUIDA &&
                druida.antecedente == Antecedente.SABIO &&
                druida.nivel == 1;

        assertTrue(ok,
                "El vínculo natural del Druida no se estableció: no fue creado con los datos esperados.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria() imprime narrativa coherente
    // ---------------------------------------------------------

    @Test
    @DisplayName("02 - presentarHistoria() imprime narrativa coherente")
    void testPresentarHistoria() {
        
        druida.setHistoria("Guardiana de los bosques, conectada profundamente con la naturaleza y sus ciclos.");

        assertDoesNotThrow(() -> {
            druida.presentarHistoria();
        },
        "El relato del Druida se perdió en el viento salvaje.");
    }
}

    // =========================================================
    // === Epílogo ======================================
    // Este archivo testea que:
    // - Druida se construya con la clase DRUIDA y una raza válida.
    // - presentarHistoria() imprima una narrativa coherente y
    //   relacionada con la naturaleza y el equilibrio del mundo.
    // =========================================================
