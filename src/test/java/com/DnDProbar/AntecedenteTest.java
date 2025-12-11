package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
@Tag("smoke")
@Tag("unit")
@Tag("critical")
public class AntecedenteTest {

    // =========================================================
    // === Narrativa ===================================
    // Antes de la aventura hubo vida, errores y decisiones.
    // Estos antecedentes moldean el carácter del héroe.
    // Aquí verificamos que sigan correctamente definidos.
    // =========================================================

    private Personaje dummy;

    @BeforeAll
    void beforeAll() {
        System.out.println("Iniciando pruebas de los orígenes del héroe...");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Finalizando pruebas de los orígenes del héroe.");
    }

    @BeforeEach
    void preparar() {
        dummy = new Personaje("Dummy", 50, Raza.ORCO, Clase.MONJE, Antecedente.CRIMINAL);
    }

    @AfterEach
    void limpiar() {
        dummy = null;
    }

    // ---------------------------------------------------------
    // TEST 1: estructura exacta del enum Antecedente
    // ---------------------------------------------------------
    @Test
    @DisplayName("01 - Estructura completa del enum Antecedente")
    void testEnumStructure() {

        Antecedente[] a = Antecedente.values();

        boolean ok =
                a.length == 4 &&
                a[0] == Antecedente.SOLDADO &&
                a[1] == Antecedente.CRIMINAL &&
                a[2] == Antecedente.SABIO &&
                a[3] == Antecedente.ACOLITO;

        assertTrue(ok,
                "El archivo de vidas pasadas fue alterado: el enum Antecedente no coincide con lo esperado.");
    }

    // ---------------------------------------------------------
    // TEST 2: formatearEnum da nombres legibles para antecedentes
    // ---------------------------------------------------------
    @Test
    @DisplayName("02 - formatearEnum genera texto legible para Antecedente")
    void testFormatting() {

        boolean ok =
                dummy.formatearEnum(Antecedente.SOLDADO).equals("Soldado") &&
                dummy.formatearEnum(Antecedente.CRIMINAL).equals("Criminal") &&
                dummy.formatearEnum(Antecedente.SABIO).equals("Sabio") &&
                dummy.formatearEnum(Antecedente.ACOLITO).equals("Acolito");

        assertTrue(ok,
                "El relato de los pasados se deformó: formatearEnum() no está presentando los antecedentes correctamente.");
    }

    // =========================================================
    // === Epílogo ======================================
    // Este archivo prueba:
    //  Que el enum Antecedente contenga los antecedentes esperados.
    //  Que formatearEnum() los convierta a texto legible y estable
    //    para la interfaz de usuario.
    // =========================================================
}