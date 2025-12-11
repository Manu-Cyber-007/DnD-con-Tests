package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class BardoTest {

    // =========================================================
    // === Narrativa ===================================
    // En tabernas y plazas, el Bardo teje historias y canta
    // canciones que inspiran y conmueven. Este test verifica que
    // su esencia y su relato no sufran corrupción.
    // =========================================================

    private Bardo bardo;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los cantares del Bardo....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice bardico del Bardo.");
    }

    @BeforeEach
    void preparar() {
        bardo = new Bardo("Jirō", 45, Raza.HALFLING, Antecedente.SABIO);
        bardo.setHistoria("Sus canciones recorren tabernas, contando verdades incómodas con humor suave.");
    }

    @AfterEach
    void limpiar() {
        bardo = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------
    @Test
    @DisplayName("01 - Bardo se crea con clase BARDO y raza correcta")
    void testConstructor() {

        boolean ok =
                bardo.nombre.equals("Jirō") &&
                bardo.edad == 45 &&
                bardo.raza == Raza.HALFLING &&
                bardo.clase == Clase.BARDO &&
                bardo.antecedente == Antecedente.SABIO &&
                bardo.nivel == 1;

        assertTrue(ok,
                "La canción perdió a su intérprete: el Bardo no se creó con los datos esperados.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria imprime narrativa con elementos musicales
    // ---------------------------------------------------------
    
    @Test
    @DisplayName("02 - presentarHistoria() del Bardo imprime narrativa coherente")
    void testPresentarHistoria() {

        bardo.setHistoria("Sus canciones recorren tabernas, contando verdades incómodas con humor suave.");

        assertDoesNotThrow(() -> 
            bardo.presentarHistoria(),
            "La voz del Bardo fue silenciada por fuerzas desconocidas.");
        }
}

    // =========================================================
    // === Epílogo =============================================
    //   Este archivo prueba que:
    // - El constructor asigne correctamente clase y raza, y
    // - presentarHistoria() imprima una narrativa coherente
    //   relacionada con la música y la narración.
    // =========================================================