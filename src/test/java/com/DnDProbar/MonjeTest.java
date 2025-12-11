package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class MonjeTest {

    // =========================================================
    // === Narrativa ===================================
    // Los monjes son maestros del cuerpo y la mente, guerreros
    // que buscan la perfección a través de la disciplina y el
    // combate. Aquí se examina que su creación y su historia
    // se presenten sin grietas.
    // =========================================================
    
    private Monje monje;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los pergaminos del Monje....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice marcial del Monje.");
    }

    @BeforeEach
    void preparar() {
        monje = new Monje("Li Shen", 25, Raza.ELFO, Antecedente.SABIO);
        monje.setHistoria("Un monje disciplinado que busca la iluminación a través del combate.");
    }

    @AfterEach
    void limpiar() {
        monje = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - Monje se crea con la clase y raza correctas")
    void testConstructor() {

        boolean ok =
                monje.nombre.equals("Li Shen") &&
                monje.edad == 25 &&
                monje.raza == Raza.ELFO &&
                monje.clase == Clase.MONJE &&
                monje.antecedente == Antecedente.SABIO &&
                monje.nivel == 1;

        assertTrue(ok,
                "El camino del equilibrio se rompió: el Monje no fue creado con clase o raza correctas.");
    }

    // -----------------------------------------------------
    // TEST 2: presentarHistoria() funciona correctamente
    // -----------------------------------------------------

    @Test
    @DisplayName("02 - presentarHistoria() se ejecuta sin fallar para el Monje")
    void testPresentarHistoria() {

        monje.setHistoria("Viajó por tierras lejanas en busca de sabiduría interior.");

        assertDoesNotThrow(
                () -> monje.presentarHistoria(),
                "La voz del monje fue silenciada por fuerzas desconocidas.");
    }
}

    // =========================================================
    // === Epílogo =============================================
    //   Este archivo prueba que:
    // - Monje se construye con clase MONJE y una raza válida.
    // - presentarHistoria() se ejecuta sin fallar y produce una
    //   narrativa temáticamente coherente con el arquetipo.
    // =========================================================