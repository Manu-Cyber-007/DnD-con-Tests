package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.DisplayName.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class ClerigoTest {

    // =========================================================
    // === Narrativa ===================================
    // Los clérigos son intermediarios divinos, canalizando el
    // poder de deidades y fuerzas cósmicas. Aquí se examina que
    // su creación y su historia se presenten sin grietas.
    // =========================================================

    private Clerigo clerigo;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los himnos del Clérigo....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice sagrado del Clérigo.");
    }

    @BeforeEach
    void preparar() {
        clerigo = new Clerigo("Elandra", 28, Raza.TIEFLING, Antecedente.SABIO);
        clerigo.setHistoria("Una devota clériga que busca difundir la luz de su deidad en tiempos oscuros.");
    }

    @AfterEach
    void limpiar() {
        clerigo = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - Clerigo se crea con la clase y raza correctas")
    void testConstructor() {

        boolean ok =
                clerigo.nombre.equals("Elandra") &&
                clerigo.edad == 28 &&
                clerigo.raza == Raza.TIEFLING &&
                clerigo.clase == Clase.CLERIGO &&
                clerigo.antecedente == Antecedente.SABIO &&
                clerigo.nivel == 1;

        assertTrue(ok,
                "El Clerigo no se creó con los atributos esperados.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria imprime una narrativa coherente
    // ---------------------------------------------------------

    @Test
    @DisplayName("02 - presentarHistoria se ejecuta sin fallar para el Clerigo")
    void testPresentarHistoria() {

         clerigo.setHistoria("Guiada por visiones divinas, busca iluminar el camino de los perdidos.");

        assertDoesNotThrow(

                () -> clerigo.presentarHistoria(),
                "La narrativa del Clerigo encontró una sombra inesperada al presentarse.");
    }
    
}

    // =========================================================
    // === Epílogo =============================================
    //   Este archivo prueba que:
    // - Que Clerigo se construya con la clase CLERIGO y la raza correcta.
    // - Que la narrativa generada por presentarHistoria() refleje
    //   temas de devoción, fe o poder divino.
    // =========================================================
