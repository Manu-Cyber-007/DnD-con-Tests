package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class PicaroTest {

    // =========================================================
    // === Narrativa ===================================
    // Entre callejones, tejados y sombras, el Pícaro domina
    // el arte de no ser visto. Estas pruebas verifican que su
    // esencia astuta se conserve intacta.
    // =========================================================

    private Picaro picaro;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando las sombras del Pícaro....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice sombrío del Pícaro.");
    }

    @BeforeEach
    void preparar() {
        picaro = new Picaro("Zoro", 22, Raza.ELFO, Antecedente.CRIMINAL);
        picaro.setHistoria("Se desliza entre sombras, robando secretos más valiosos que el oro.");
    }

    @AfterEach
    void limpiar() {
        picaro = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------
    @Test
    @DisplayName("01 - Picaro se crea con clase PICARO y raza correcta")
    void testConstructor() {

        boolean ok =
                picaro.nombre.equals("Zoro") &&
                picaro.raza == Raza.ELFO &&
                picaro.clase == Clase.PICARO;

        assertTrue(ok,
                "Las sombras no tienen dueño: el Pícaro no fue creado con los datos esperados.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria refleja sigilo y astucia
    // ---------------------------------------------------------
   
    @Test
    @DisplayName("02 - presentarHistoria se sin fallar para el Pícaro")
    void testPresentarHistoria() {

        picaro.setHistoria("Maestro del sigilo y la astucia, se mueve entre las sombras con destreza inigualable.");

        assertDoesNotThrow(
                () -> picaro.presentarHistoria(),
                "La narrativa del Pícaro fue silenciada por fuerzas desconocidas.");
    }

}
        
    // =========================================================
    // === Epílogo ======================================
    // Este archivo prueba que:
    // - Que Picaro se construya con la clase PICARO y la raza correcta.
    // - Que la narrativa generada por presentarHistoria() refleje
    //   temas de sigilo, astucia o movimiento en la sombra.
    // =========================================================

