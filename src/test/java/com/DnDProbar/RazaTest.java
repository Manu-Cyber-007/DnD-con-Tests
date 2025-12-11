package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("smoke")
@Tag("unit")
@Tag("critical")
public class RazaTest {

    // =========================================================
    // === Narrativa ===================================
    // Cuando los primeros linajes fueron tallados en piedra
    // divina, las razas definieron el destino de cada héroe.
    // Estas pruebas vigilan que esos cimientos sigan intactos.
    // =========================================================

    private Personaje dummy;

    @BeforeAll
    void beforeAll() {
        System.out.println("Iniciando pruebas del linaje ancestral de las Razas...");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Las pruebas de linaje ancestral han concluido. Los espíritus vuelven a descansar.");
    }

    @BeforeEach
    void beforeEach() {
        dummy = new Personaje("Dummy", 20, Raza.HUMANO, Clase.BARDO, Antecedente.SABIO);
    }

    @AfterEach
    void afterEach() {
        dummy = null;
    }

    // ---------------------------------------------------------
    // TEST 1: estructura exacta del enum Raza
    // ---------------------------------------------------------
    @Test
    @DisplayName("01 - Estructura completa del enum Raza")
    void testEnumStructure() {

        Raza[] r = Raza.values();

        boolean ok =
                r.length == 9 &&
                r[0] == Raza.ENANO &&
                r[1] == Raza.ELFO &&
                r[2] == Raza.HALFLING &&
                r[3] == Raza.HUMANO &&
                r[4] == Raza.DRAGONBORN &&
                r[5] == Raza.GNOMO &&
                r[6] == Raza.GOLIAT &&
                r[7] == Raza.ORCO &&
                r[8] == Raza.TIEFLING;

        assertTrue(ok,
                "El tapiz de razas se deshilachó: el orden o contenido del enum Raza no coincide con lo esperado.");
    }

    // ---------------------------------------------------------
    // TEST 2: formatearEnum devuelve texto capitalizado
    // ---------------------------------------------------------
    @Test
    @DisplayName("02 - Formateo correcto de cada raza mediante formatearEnum()")
    void testFormatting() {

        boolean ok =
                dummy.formatearEnum(Raza.ENANO).equals("Enano") &&
                dummy.formatearEnum(Raza.ELFO).equals("Elfo") &&
                dummy.formatearEnum(Raza.HALFLING).equals("Halfling") &&
                dummy.formatearEnum(Raza.HUMANO).equals("Humano") &&
                dummy.formatearEnum(Raza.DRAGONBORN).equals("Dragonborn") &&
                dummy.formatearEnum(Raza.GNOMO).equals("Gnomo") &&
                dummy.formatearEnum(Raza.GOLIAT).equals("Goliat") &&
                dummy.formatearEnum(Raza.ORCO).equals("Orco") &&
                dummy.formatearEnum(Raza.TIEFLING).equals("Tiefling");

        assertTrue(ok,
                "La pluma arcana falló: el formateo de las razas no respeta la capitalización esperada.");
    }

    // =========================================================
    // === Epílogo ======================================
    // Este archivo testea:
    // 1) Que el enum Raza contenga exactamente los linajes esperados.
    // 2) Que formatearEnum() genere un texto legible y capitalizado
    //    de forma consistente para cada valor de Raza.
    // =========================================================
}