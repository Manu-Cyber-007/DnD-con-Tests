package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("unit")
@Tag("creation")
@Tag("narrative")
@Tag("model")
public class PersonajeGenericoTest {

    // =========================================================
    // === Narrativa ===================================
    // Los personajes genéricos son el lienzo en blanco de
    // cualquier aventura. Aquí se examina que su creación y
    // su historia se presenten sin grietas.
    // =========================================================

    private Personaje personaje;

    @BeforeAll
    void beforeAll() {
        System.out.println("Forjando los cimientos del Personaje Genérico....");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Cierre del códice fundamental del Personaje Genérico.");
    }

    @BeforeEach
    void preparar() {
        personaje = new Personaje("Aventurero", 25, Raza.DRAGONBORN, Clase.PALADIN, Antecedente.CRIMINAL);
        personaje.setHistoria("Un aventurero sin igual, buscando su destino en tierras desconocidas.");
    }

    @AfterEach
    void limpiar() {
        personaje = null;
    }

    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente clase y raza
    // ---------------------------------------------------------

    @Test
    @DisplayName("01 - PersonajeGenerico se crea con la clase y raza correctas")
    void testConstructor() {

        boolean ok =
                personaje.nombre.equals("Aventurero") &&
                personaje.edad == 25 &&
                personaje.raza == Raza.DRAGONBORN &&
                personaje.clase == Clase.PALADIN &&
                personaje.antecedente == Antecedente.CRIMINAL &&
                personaje.nivel == 1;

        assertTrue(ok,
                "El constructor de PersonajeGenerico no asigna correctamente los atributos.");
    }

    // ---------------------------------------------------------
    // TEST 2: presentarHistoria se ejecuta sin fallar
    // ---------------------------------------------------------

    @Test
    @DisplayName("02 - presentarHistoria se ejecuta sin fallar para PersonajeGenerico")
    void testPresentarHistoria() {

        assertDoesNotThrow(

                () -> personaje.presentarHistoria(),
                "presentarHistoria() lanzó una excepción inesperada."
        );
    }

    // ---------------------------------------------------------
    // TEST 3: setHistoria guarda el relato sin corromperlo
    // ---------------------------------------------------------

    @Test
    @DisplayName("03 - La historia se almacena de forma íntegra al usar setHistoria()")
    void testSetHistoria() {

        String lore = "Criado entre ruinas, ahora protege a los vivos.";
        personaje.setHistoria(lore);

        boolean ok = personaje.historia.equals(lore);

        assertTrue(
                ok,
                "El relato del personaje genérico se desfiguró en el camino: el texto almacenado no coincide con el esperado."
        );
    }

    // ---------------------------------------------------------
    // TEST 4: Integridad general tras varias asignaciones
    // ---------------------------------------------------------

    @Test
    @DisplayName("04 - El PersonajeGenerico mantiene coherencia tras múltiples asignaciones")
    void testIntegridadGeneral() {

        personaje.setHistoria("Un héroe olvidado que resurge.");
        personaje.setAtributos(14, 12, 10, 8, 16, 11);

        boolean ok =
                personaje.nombre.equals("Aventurero") &&
                personaje.edad == 25 &&
                personaje.raza == Raza.DRAGONBORN &&
                personaje.clase == Clase.PALADIN &&
                personaje.antecedente == Antecedente.CRIMINAL &&
                personaje.nivel == 1 &&
                personaje.historia.equals("Un héroe olvidado que resurge.") &&
                personaje.fuerza == 14 &&
                personaje.destreza == 12 &&
                personaje.constitucion == 10 &&
                personaje.inteligencia == 8 &&
                personaje.sabiduria == 16 &&
                personaje.carisma == 11;
        
            assertTrue( 
                ok,
                "El PersonajeGenerico perdió coherencia tras múltiples asignaciones."
        );

    }
}

// =========================================================
// === Epílogo =============================================
//   Este archivo prueba que:
// - PersonajeGenerico se construye con clase y raza correctas.
// - presentarHistoria() se ejecuta sin fallar.
// =========================================================