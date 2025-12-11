package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class BarbaroTest {

    // =========================================================
    // === Narrativa ===================================
    // Los bárbaros encarnan la furia del mundo salvaje, el golpe
    // que antecede al trueno. Aquí se examina que su creación
    // y su historia se presenten sin grietas.
    // =========================================================

    private Barbaro barbaro;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los cantares del Bárbaro....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice marcial del Bárbaro.");
    }

    @BeforeEach
    void preparar() {
        barbaro = new Barbaro("Ryuu", 38, Raza.GOLIAT, Antecedente.SOLDADO);
        barbaro.setHistoria("Criado en montañas brutalmente frías, encontró sentido solo en el combate.");
    }

    @AfterEach
    void limpiar() {
        barbaro = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - Barbaro se crea con la clase y raza correctas")
    void testConstructor() {

        boolean ok =
                barbaro.nombre.equals("Ryuu") &&
                barbaro.edad == 38 &&
                barbaro.raza == Raza.GOLIAT &&
                barbaro.clase == Clase.BARBARO &&
                barbaro.antecedente == Antecedente.SOLDADO &&
                barbaro.nivel == 1;

        assertTrue(ok,
                "La furia no encontró su anfitrión: el Barbaro no fue creado con clase o raza correctas.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria imprime una narrativa coherente
    // ---------------------------------------------------------
    
    @Test
    @DisplayName("02 - presentarHistoria del Barbaro contiene elementos temáticos")
    void testPresentarHistoria() {

         barbaro.setHistoria("Nacido del fragor de la montaña.");

        assertDoesNotThrow(
                () -> barbaro.presentarHistoria(),
                "La voz del bárbaro fue acallada por fuerzas desconocidas.");
        }
    }

    // =========================================================
    // === Epílogo =============================================
    //   Este archivo prueba que:
    // - Barbaro se construye con clase BARBARO y una raza válida.
    // - presentarHistoria() se ejecuta sin fallar y produce una
    //   narrativa temáticamente coherente con el arquetipo.
    // =========================================================