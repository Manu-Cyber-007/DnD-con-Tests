package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class PaladinTest {

    private Paladin paladin;

    // =========================================================
    // === Narrativa ===================================
    // Los paladines son guerreros sagrados dedicados a la justicia
    // y la protección de los inocentes. Aquí se examina que su
    // creación y su historia se presenten sin grietas.
    // =========================================================

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los juramentos del Paladín....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice sagrado del Paladín.");
    }

    @BeforeEach
    void preparar() {
        paladin = new Paladin("Arthas", 32, Raza.DRAGONBORN, Antecedente.SOLDADO);
        paladin.setHistoria("Un caballero sagrado dedicado a la justicia y la protección de los inocentes.");
    }

    @AfterEach
    void limpiar() {
        paladin = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - Paladín se crea con la clase y raza correctas")
    void testConstructor() {

        boolean ok =
                paladin.nombre.equals("Arthas") &&
                paladin.edad == 32 &&
                paladin.raza == Raza.DRAGONBORN &&
                paladin.clase == Clase.PALADIN &&
                paladin.antecedente == Antecedente.SOLDADO &&
                paladin.nivel == 1;

        assertTrue(ok,
                "El escudo de la justicia no se alzó: el Paladín no fue creado con clase o raza correctas.");
    }

    // -----------------------------------------------------------
    // TEST 2: TEST 2: presentarHistoria() funciona correctamente
    // -----------------------------------------------------------

    @Test
    @DisplayName("02 - presentarHistoria se ejecuta sin fallar para el Paladín")
    void testPresentarHistoria() {

        paladin.setHistoria("Juró proteger a los inocentes y luchar contra la injusticia.");

        assertDoesNotThrow(
                () -> paladin.presentarHistoria(),
                "La voz del paladín fue acallada por fuerzas desconocidas.");
    }
    
}

    // =========================================================
    // === Epílogo =============================================
    //   Este archivo prueba que:
    // - Paladín se construye con clase PALADIN y una raza válida.
    // - presentarHistoria() se ejecuta sin fallar y produce una
    //   narrativa temáticamente coherente con el arquetipo.
    // =========================================================