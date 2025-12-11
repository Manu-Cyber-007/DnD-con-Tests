package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("smoke")
@Tag("unit")
@Tag("critical")
public class ClaseTest {

    // =========================================================
    // === Narrativa ==========================================
    // Antes de que existieran grimorios o espadas malditas,
    // las clases definían el destino de cada héroe.
    // Aquí se examina si cada arquetipo está correctamente declarado.
    // =========================================================

    private Personaje dummy;

    @BeforeAll
    void beforeAll() {
        System.out.println("Iniciando pruebas de las clases heroicas...");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Finalizando pruebas de las clases heroicas.");
    }

    @BeforeEach
    void preparar() {
        dummy = new Personaje("Dummy", 25, Raza.ELFO, Clase.MAGO, Antecedente.SABIO);
    }

    @AfterEach
    void limpiar() {
        dummy = null;
    }

    // ---------------------------------------------------------
    // TEST 1: estructura exacta del enum Clase
    // ---------------------------------------------------------
    @Test
    @DisplayName("01 - Estructura completa del enum Clase")
    void testEnumStructure() {

        Clase[] c = Clase.values();

        boolean ok =
                c.length == 13 &&
                c[0] == Clase.BARBARO &&
                c[1] == Clase.BARDO &&
                c[2] == Clase.BRUJO &&
                c[3] == Clase.CLERIGO &&
                c[4] == Clase.COMBATIENTE &&
                c[5] == Clase.DRUIDA &&
                c[6] == Clase.GUARDABOSQUES &&
                c[7] == Clase.HECHICERO &&
                c[8] == Clase.MAGO &&
                c[9] == Clase.MONJE &&
                c[10] == Clase.PALADIN &&
                c[11] == Clase.ARTIFICIERO &&
                c[12] == Clase.PICARO;

        assertTrue(ok,
                "El catálogo de clases fue alterado: el enum Clase no coincide en orden o contenido.");
    }

    // ---------------------------------------------------------
    // TEST 2: formatearEnum devuelve texto legible para clases
    // ---------------------------------------------------------
    @Test
    @DisplayName("02 - formatearEnum genera nombres legibles para Clase")
    void testFormatting() {

        boolean ok =
                dummy.formatearEnum(Clase.BARBARO).equals("Barbaro") &&
                dummy.formatearEnum(Clase.BARDO).equals("Bardo") &&
                dummy.formatearEnum(Clase.BRUJO).equals("Brujo") &&
                dummy.formatearEnum(Clase.CLERIGO).equals("Clerigo") &&
                dummy.formatearEnum(Clase.COMBATIENTE).equals("Combatiente") &&
                dummy.formatearEnum(Clase.DRUIDA).equals("Druida") &&
                dummy.formatearEnum(Clase.GUARDABOSQUES).equals("Guardabosques") &&
                dummy.formatearEnum(Clase.HECHICERO).equals("Hechicero") &&
                dummy.formatearEnum(Clase.MAGO).equals("Mago") &&
                dummy.formatearEnum(Clase.MONJE).equals("Monje") &&
                dummy.formatearEnum(Clase.PALADIN).equals("Paladin") &&
                dummy.formatearEnum(Clase.ARTIFICIERO).equals("Artificiero") &&
                dummy.formatearEnum(Clase.PICARO).equals("Picaro");


        assertTrue(ok,
                "La transcripción de las sendas heroicas es defectuosa: el formateo de Clase no es el esperado.");
    }

    // =========================================================
    // === Epílogo ======================================
    //  Este archivo valida:
    // - Que el enum Clase contenga todas las clases esperadas.
    // - Que formatearEnum() permita mostrar dichas clases en
    //    formato legible y consistente.
    // =========================================================
}