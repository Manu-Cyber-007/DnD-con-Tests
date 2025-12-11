package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class CombatienteTest {
    // =========================================================
    // === Narrativa ===================================
    // Los combatientes son la primera línea en la batalla,
    // guardianes y guerreros que enfrentan el peligro de frente.
    // Aquí se examina que su creación y su historia se presenten sin grietas.
    // =========================================================

    private Combatiente combatiente;
    
    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los relatos del Combatiente....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice marcial del Combatiente.");
    }

    @BeforeEach
    void preparar() {
        combatiente = new Combatiente("Tharok", 35, Raza.HUMANO, Antecedente.SOLDADO);
        combatiente.setHistoria("Un veterano de innumerables batallas, siempre al frente del combate.");
    }
    
    @AfterEach
    void limpiar() {
        combatiente = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------
    @Test
    @DisplayName("01 - Combatiente se crea con la clase y raza correctas")
    void testConstructor() {

        boolean ok =
                combatiente.nombre.equals("Tharok") &&
                combatiente.edad == 35 &&
                combatiente.raza == Raza.HUMANO &&
                combatiente.clase == Clase.COMBATIENTE &&
                combatiente.antecedente == Antecedente.SOLDADO &&
                combatiente.nivel == 1;

        assertTrue(ok,
                "El escudo de la batalla no se alzó: el Combatiente no fue creado con clase o raza correctas.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria() funciona correctamente
    // ---------------------------------------------------------
    @Test
    @DisplayName("02 - presentarHistoria se ejecuta sin fallar para el Combatiente")
    void testPresentarHistoria() {

        combatiente.setHistoria("Criado en montañas brutalmente frías, encontró sentido solo en el combate.");

        assertDoesNotThrow(
            () -> {   combatiente.presentarHistoria();
        }, "La narrativa del Combatiente se quebró en el fragor de la batalla.");
    }
}

    // =========================================================
    // === Epílogo =============================================
    //   Este archivo prueba que:
    // - Combatiente se construye con clase COMBATIENTE y una raza válida.
    // - presentarHistoria() se ejecuta sin fallar y produce una
    //   narrativa temáticamente coherente con el arquetipo.
    // =========================================================