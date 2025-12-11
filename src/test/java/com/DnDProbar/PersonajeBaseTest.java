
package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Tag("critical")
@Tag("unit")
@Tag("regression")
@Tag("model")
public class PersonajeBaseTest {

    // =========================================================
    // === Narrativa ===================================
    // En este recinto se evalúa el núcleo de cada héroe. Aquí se pone a prueba
    // la esencia que comparten todas las clases del mundo: fuerza, ingenio,
    // voluntades y orígenes. Si PersonajeBase falla, todo linaje cae con él.
    // Estos ensayos aseguran que el espíritu del aventurero —sus atributos,
    // su historia, su raza, su clase y su pasado— surja firme, íntegro y sin grietas.
    // =========================================================



    private PersonajeBase pj;

    @BeforeAll
    void iniciar() {
        System.out.println("== Iniciando pruebas del corazón del aventurero (PersonajeBase) ==");
    }

    @AfterAll
    void finalizar() {
        System.out.println("== Finalizando pruebas del núcleo del héroe (PersonajeBase) ==");
    }

    @BeforeEach
    void preparar() {
        pj = new PersonajeGenerico("Mikasa", 20, Raza.HUMANO, Clase.COMBATIENTE, Antecedente.SOLDADO);
    }

    @AfterEach
    void limpiar() {
        pj = null;
    }


    // ---------------------------------------------------------
    // TEST 1: Constructor asigna correctamente los datos base
    // ---------------------------------------------------------

    @Test
    @Order(1)
    @DisplayName("01 - Constructor almacena nombre, edad, raza, clase y antecedente")
    void testConstructor() {

        boolean ok =
                pj.nombre.equals("Mikasa") &&
                pj.edad == 20 &&
                pj.raza == Raza.HUMANO &&
                pj.clase == Clase.COMBATIENTE &&
                pj.antecedente == Antecedente.SOLDADO &&
                pj.nivel == 1;

        assertTrue(ok,
                "El aventurero no emergió correctamente del ritual: alguno de sus datos base no coincide.");
    }


    // ---------------------------------------------------------
    // TEST 2: Seteo de atributos numéricos (fuerza, destreza…)
    // ---------------------------------------------------------

    @Test
    @Order(2)
    @DisplayName("02 - Atributos y modificadores se asignan correctamente")
    void testAtributosYModificadores() {

        pj.setAtributos(15, 12, 14, 10, 8, 16);

        boolean ok =
                pj.fuerza == 15 && pj.getModificador(15) == 2 &&
                pj.destreza == 12 && pj.getModificador(12) == 1 &&
                pj.constitucion == 14 && pj.getModificador(14) == 2 &&
                pj.inteligencia == 10 && pj.getModificador(10) == 0 &&
                pj.sabiduria == 8 && pj.getModificador(8) == -1 &&
                pj.carisma == 16 && pj.getModificador(16) == 3;

        assertTrue(ok,
                "Los atributos no fueron imbuídos correctamente en el alma del héroe.");
    }


    // ---------------------------------------------------------
    // TEST 3: Cálculo del modificador según D&D
    // ---------------------------------------------------------

    @Test
    @Order(3)
    @DisplayName("03 - Cálculo de modificadores estilo D&D es correcto")
    void testModificadores() {

        boolean ok =
                pj.getModificador(10) == 0 &&
                pj.getModificador(12) == 1 &&
                pj.getModificador(8) == -1 &&
                pj.getModificador(18) == 4;

        assertTrue(ok,
                "La geometría arcana de los modificadores no responde a las reglas del universo.");
    }


    // ---------------------------------------------------------
    // TEST 4: formatearEnum devuelve texto capitalizado
    // ---------------------------------------------------------

     @Test
    @Order(4)
    @DisplayName("04 - formatearEnum produce nombres capitalizados correctamente")
    void testFormatearEnum() {

        boolean ok =
                pj.formatearEnum(Raza.DRAGONBORN).equals("Dragonborn") &&
                pj.formatearEnum(Clase.BARDO).equals("Bardo") &&
                pj.formatearEnum(Antecedente.CRIMINAL).equals("Criminal");

        assertTrue(ok,
                "El artesano lingüístico falló: el formateo de enums no produce la capitalización esperada.");
    }


    // ---------------------------------------------------------
    // TEST 5: setHistoria almacena la historia adecuadamente
    // ---------------------------------------------------------

    @Test
    @Order(5)
    @DisplayName("05 - La historia del personaje se almacena correctamente")
    void testHistoria() {

        String lore = "Nacida entre cenizas, entrenada para la guerra.";
        pj.setHistoria(lore);

        boolean ok = pj.historia.equals(lore);

        assertTrue(ok,
                "El relato del héroe se perdió en el éter: la historia no coincide.");
    }


    // ---------------------------------------------------------
    // TEST 6: Validar que mostrarFicha no arroja errores
    // ---------------------------------------------------------

    @Test
    @Order(6)
    @DisplayName("06 - mostrarFicha no lanza excepciones durante su ejecución")
    void testMostrarFichaNoLanza() {

        assertDoesNotThrow(
                () -> pj.mostrarFicha(),
                "El pergamino de la ficha se rasgó al invocarlo: surgió una interrupción mística inesperada."
        );
    }

    // ================================================================
    // === Epílogo =============================================
    // Este archivo valida el núcleo funcional de PersonajeBase:
    // - construcción
    // - asignación de atributos
    // - cálculo de modificadores
    // - formateo de enums
    // - almacenamiento de historia
    // - generación de ficha sin excepciones
    //  Esta suite garantiza la estabilidad fundamental del sistema
    //  de personajes. Si PersonajeBase funciona, todas las clases derivadas
    //  heredarán un cimiento sólido y predecible.
    // ================================================================
}