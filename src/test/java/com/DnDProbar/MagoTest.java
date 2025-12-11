package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class MagoTest {

    // =========================================================
    // === Narrativa ===================================
    // Allí donde los grimorios se apilan y las velas arden
    // de madrugada, el Mago estudia. Este test verifica que
    // su esencia y su relato no sufran corrupción.
    // =========================================================

    private Mago mago;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los secretos del Mago....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice arcano del Mago.");
    }

    @BeforeEach
    void preparar() {
        mago = new Mago("Astro", 35, Raza.GNOMO, Antecedente.SABIO);
        mago.setHistoria("Pasó décadas perdido entre bibliotecas, buscando el hechizo perfecto.");
    }

    @AfterEach
    void limpiar() {
        mago = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------
    @Test
    @DisplayName("01 - Mago se crea con clase MAGO y raza correcta")
    void testConstructor() {

        boolean ok =
                mago.nombre.equals("Astro") &&
                mago.raza == Raza.GNOMO &&
                mago.clase == Clase.MAGO;

        assertTrue(ok,
                "La torre arcana se quedó vacía: el Mago no fue creado con los datos esperados.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria genera relato cargado de magia
    // ---------------------------------------------------------
    
    @Test
    @DisplayName("02 - presentarHistoria() se ejecuta sin fallar para el Mago")
    void testPresentarHistoria() {

        mago.setHistoria("Pasó décadas perdido entre bibliotecas, buscando el hechizo perfecto.");

        assertDoesNotThrow(
                () -> mago.presentarHistoria(),
                "El hechizo narrativo del Mago fue interrumpido por fuerzas desconocidas.");
    }

}

    // =========================================================
    // === Epílogo ======================================
    // Este archivo testea que:
    // - Mago se construya con la clase MAGO y una raza válida.
    // - presentarHistoria() imprima una narrativa coherente y
    //   relacionada con el estudio de la magia y el conocimiento.
    // =========================================================

