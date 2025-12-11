package com.DnDProbar;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.lang.reflect.Method;

/**
 * ✦ CharacterSheetTest ✦
 *
 * En este archivo se somete a juicio al ritual completo de creación de personaje.
 * Desde el primer trazo del nombre hasta el último punto de vida calculado,
 * cada decisión del aventurero es simulada desde la quietud de la consola.
 *
 * Aquí comprobamos que el flujo de creación no se rompa,
 * que las elecciones de raza, clase y antecedente se respeten,
 * que los atributos se registren de forma coherente
 * y que la historia del héroe alcance a ser contada sin interrupciones.
 */

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Tag("integration")
@Tag("critical")
@Tag("regression")
@Tag("flow")
public class CharacterSheetTest {

    private PrintStream originalOut;

    @BeforeAll
    void beforeAll() {
        System.out.println("Iniciando CharacterSheetTest: explorando las artes secretas del creador de héroes...");
    }

    @AfterAll
    void afterAll() {
        System.out.println("Finalizando CharacterSheetTest: los grimorios de creación se cierran en silencio.");
    }

    @BeforeEach
    void beforeEach() {
        originalOut = System.out;
    }

    @AfterEach
    void afterEach() {
        // Restaurar salida estándar para no interferir con otros tests
        System.setOut(originalOut);
    }

    /**
     * Ejecuta CharacterSheet.main con un script de entrada simulado.
     */
    private String runWithInput(String inputScript) {
        byte[] bytes = inputScript.getBytes(StandardCharsets.UTF_8);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(bytes));
        System.setOut(new PrintStream(out));

        CharacterSheet.main(new String[0]);

        return out.toString(StandardCharsets.UTF_8);
    }

    // ---------------------------------------------------------
    // TEST 1: Flujo completo con atributos manuales y vida máxima
    // ---------------------------------------------------------
    @Test
    @Order(1)
    @DisplayName("01 - Flujo completo manual: Mikasa elfa maga con HP calculado al máximo")
    void testFlujoManualConVidaMaxima() {

        // Simulación de entrada:
        // Nombre: Mikasa
        // Edad: 19
        // Raza: 2 (ELFO)
        // Clase: 9 (MAGO)
        // Antecedente: 3 (SABIO)
        // Atributos manuales: no
        //   Fuerza: 15
        //   Destreza: 14
        //   Constitución: 12
        //   Inteligencia: 10
        //   Sabiduría: 8
        //   Carisma: 16
        // HP: no (usar máximo del dado)
        // Historia: "Mikasa entrenó entre ruinas y estrellas."
        String input = String.join("\n",
                "Mikasa",                // Nombre
                "19",                    // Edad
                "2",                     // Raza: ELFO
                "9",                     // Clase: MAGO
                "3",                     // Antecedente: SABIO
                "no",                    // Atributos automáticos? -> no (manual)
                "15",                    // Fuerza
                "14",                    // Destreza
                "12",                    // Constitución
                "10",                    // Inteligencia
                "8",                     // Sabiduría
                "16",                    // Carisma
                "no",                    // ¿Tirar dado para vida? -> no (máximo)
                "Mikasa entrenó entre ruinas y estrellas." // Historia
        ) + "\n";

        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        System.setIn(in);
        System.setOut(new PrintStream(out));

        assertDoesNotThrow(
                () -> CharacterSheet.main(new String[0]),
                "El flujo manual completo se interrumpió inesperadamente."
        );

        String consola = out.toString(StandardCharsets.UTF_8);

        boolean ok =
                consola.contains("Nombre: Mikasa") &&
                consola.contains("Edad: 19 años") &&
                consola.contains("Raza: Elfo") &&
                consola.contains("Clase: Mago") &&
                consola.contains("Antecedente: Sabio") &&
                consola.contains("Fuerza ............. 15 (+2)") &&
                consola.contains("Constitución ............. 12 (+1)") &&
                consola.contains("Carisma ............. 16 (+3)") &&
                consola.contains("Puntos de Vida (HP inicial): 7") && // d6 (6) + CON(+1)
                consola.contains("Mikasa entrenó entre ruinas y estrellas.");

        assertTrue(ok,
                "El ritual manual no dejó la ficha como se esperaba: algunos datos clave no aparecieron en la salida.");
    }


    // ---------------------------------------------------------
    // TEST 2: Flujo con atributos automáticos y vida con tirada manual
    // ---------------------------------------------------------
    @Test
    @Order(2)
    @DisplayName("02 - Flujo automático: Ryuu humano bárbaro con tirada de vida manual")
    void testFlujoAutoConVidaTirada() {

        // Simulación de entrada:
        // Nombre: Ryuu
        // Edad: 30
        // Raza: 4 (HUMANO)
        // Clase: 1 (BARBARO)
        // Antecedente: 1 (SOLDADO)
        // Atributos automáticos: si
        // HP: si (tirada)
        //   Tirada: 10
        // Historia: "Ryuu caminó sobre brasas y viento."
        String input = String.join("\n",
                "Ryuu",                       // Nombre
                "30",                         // Edad
                "4",                          // Raza: HUMANO
                "1",                          // Clase: BARBARO
                "1",                          // Antecedente: SOLDADO
                "si",                         // ¿Tirar atributos automáticamente? -> sí
                "si",                         // ¿Tirar dado para vida? -> sí
                "10",                         // Resultado de la tirada de d12
                "Ryuu caminó sobre brasas y viento." // Historia
        ) + "\n";

        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        System.setIn(in);
        System.setOut(new PrintStream(out));

        assertDoesNotThrow(
                () -> CharacterSheet.main(new String[0]),
                "El flujo automático con tirada de vida fue interrumpido por fuerzas extrañas."
        );

        String consola = out.toString();

        // Sabemos que:
        // - debe usar d12 (bárbaro)
        // - se imprime el texto de dado de golpe
        // - debe aparecer Ryuu, Humano, Barbaro, Soldado
        // - debe mostrarse algún valor de HP inicial coherente (>=1)
        boolean contieneDatosBase =
                consola.contains("Nombre: Ryuu") &&
                consola.contains("Edad: 30 años") &&
                consola.contains("Raza: Humano") &&
                consola.contains("Clase: Barbaro") &&
                consola.contains("Antecedente: Soldado") &&
                consola.contains("Tu clase usa un dado de golpe d12.");

        // Intentamos localizar la línea de HP inicial y verificar que contenga un entero.
        int idx = consola.indexOf("Puntos de Vida (HP inicial):");
        boolean hpValido = false;
        if (idx != -1) {
            String resto = consola.substring(idx);
            // Ejemplo de línea: " Puntos de Vida (HP inicial): 12"
            String[] partes = resto.split(":");
            if (partes.length > 1) {
                String despuesDeDosPuntos = partes[1].trim();
                String numeroHp = despuesDeDosPuntos.split("\\s+")[0];
                try {
                    int hp = Integer.parseInt(numeroHp);
                    hpValido = (hp >= 1 && hp <= 30);
                } catch (NumberFormatException e) {
                    hpValido = false;
                }
            }
        }

        boolean ok = contieneDatosBase && hpValido;

        assertTrue(ok,
                "El flujo automático no produjo una ficha coherente: faltan datos clave o los puntos de vida no parecen válidos.");
    }

    // ---------------------------------------------------------
    // TEST 3: Flujo completo con atributos manuales y tirada de vida con errores
    // ---------------------------------------------------------
    
    @Test
    @Order(3)
    @DisplayName("03 - Atributos manuales y tirada de vida con entradas inválidas")
     void testFlujoManualConErrores() {
        // Simulación de entrada:
        // Nombre: Ryuu
        // Edad: "veinte" (error)
        // Edad: 20
        // Raza: 10 (error)
        // Raza: 1 (ENANO)
        // Clase: 0 (error)
        // Clase: 5 (COMBATIENTE)
        // Antecedente: 4 (error)
        // Antecedente: 2 (CRIMINAL)
        // Atributos manuales: no
        //   Fuerza: 20 (error)
        //   Fuerza: 14
        //   Destreza: -1 (error)
        //   Destreza: 12
        //   Constitución: hola (error)
        //   Constitución: 13
        //   Inteligencia: 2 (error)
        //   Inteligencia: 10
        //   Sabiduría: 15
        //   Carisma: 16
        // HP: si (tirada)
        //   Tirada: 15 (error)
        //   Tirada: no (error)
        //   Tirada: 0 (error)
        //   Tirada: 8
        // Historia: "Ryuu superó todos los obstáculos."

     String script = String.join("\n",
            "Ryuu",                       // Nombre
            "veinte",                    // Edad inválida (texto)
            "0",                         // Edad inválida (no positivo)
            "20",                        // Edad válida
            "10",                        // Raza inválida
            "1",                         // Raza: ENANO
            "0",                         // Clase inválida
            "5",                         // Clase: COMBATIENTE
            "5",                         // Antecedente inválido
            "2",                         // Antecedente: CRIMINAL
            "no",                        // Atributos automáticos? -> no (manual)
            "20",                        // Fuerza inválida (>18)
            "14",                        // Fuerza válida
            "-1",                        // Destreza inválida (<3)
            "12",                        // Destreza válida
            "hola",                      // Constitución inválida (texto)
            "13",                        // Constitución válida
            "2",                         // Inteligencia inválida (<3)
            "10",                        // Inteligencia válida
            "15",                        // Sabiduría válida
            "16",                        // Carisma válida
            "si",                        // ¿Tirar dado para vida? -> sí
            "15",                        // Tirada inválida (>d10)
            "0",                         // Tirada inválida (<1)
            "8",                         // Tirada válida
            "Ryuu superó todos los obstáculos." // Historia
    ) + "\n";

    // Ejecutamos el flujo y capturamos la salida real
    String salida = assertDoesNotThrow(
            () -> runWithInput(script),
            "El flujo con entradas inválidas se interrumpió inesperadamente."
    );

    boolean ok =
            // Errores de edad
            salida.contains("Entrada inválida. Por favor, ingresa un número válido para la edad.") &&
            salida.contains("Valor inválido. La edad debe ser un número positivo mayor que cero.") &&

            // Errores de selección de raza/clase/antecedente
            salida.contains("Opción inválida. Debes elegir un número entre 1 y " + Raza.values().length + ".") &&
            salida.contains("Opción inválida. Debes elegir un número entre 1 y " + Clase.values().length + ".") &&
            salida.contains("Opción inválida. Debes elegir un número entre 1 y " + Antecedente.values().length + ".") &&

            // Errores de atributos manuales (rango 3-18 y entrada no numérica)
            salida.contains("Valor inválido. Debe estar entre 3 y 18.") &&
            salida.contains("Entrada inválida. Por favor, ingresa un número entre 3 y 18.") &&

            // Errores de tirada de vida (combatiente => d10)
            salida.contains("Valor inválido. Debe estar entre 1 y 10.") &&

            // Ficha final coherente
            salida.contains("Nombre: Ryuu") &&
            salida.contains("Edad: 20 años") &&
            salida.contains("Raza: Enano") &&
            salida.contains("Clase: Combatiente") &&
            salida.contains("Antecedente: Criminal") &&
            salida.contains("Fuerza ............. 14 (+2)") &&
            salida.contains("Destreza ............. 12 (+1)") &&
            salida.contains("Constitución ............. 13 (+1)") &&
            salida.contains("Puntos de Vida (HP inicial): 9") && // d10 (8) + CON(+1)
            salida.contains("Ryuu superó todos los obstáculos.");

    assertTrue(ok,
            "El flujo con entradas inválidas no manejó todos los errores esperados o no produjo la ficha correcta al final.");
}



    // ---------------------------------------------------------
    // TEST 4: Manejo de edad inválida (texto y número no positivo)
    // ---------------------------------------------------------
    @Test
    @Order(4)
    @DisplayName("03 - Manejo robusto de edad inválida antes de continuar el flujo")
    void testManejoEdadInvalida() {

        // Simulación de entrada:
        // Nombre: Venom
        // Edad: "abc" -> texto no válido
        // Edad: "-5"  -> número no válido
        // Edad: "22"  -> válido
        // Raza: 1 (ENANO)
        // Clase: 5 (COMBATIENTE)
        // Antecedente: 2 (CRIMINAL)
        // Atributos manuales: no
        //   Fuerza...Carisma: 10 todos
        // HP: no (máximo)
        // Historia: "Venom observa en silencio."
        String input = String.join("\n",
                "Venom",                 // Nombre
                "abc",                   // Edad inválida (texto)
                "-5",                    // Edad inválida (no positiva)
                "22",                    // Edad válida
                "1",                     // Raza: ENANO
                "5",                     // Clase: COMBATIENTE
                "2",                     // Antecedente: CRIMINAL
                "no",                    // Atributos automáticos? -> no
                "10",                    // Fuerza
                "10",                    // Destreza
                "10",                    // Constitución
                "10",                    // Inteligencia
                "10",                    // Sabiduría
                "10",                    // Carisma
                "no",                    // HP: no (máximo del dado)
                "Venom observa en silencio." // Historia
        ) + "\n";

        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        System.setIn(in);
        System.setOut(new PrintStream(out));

        assertDoesNotThrow(
                () -> CharacterSheet.main(new String[0]),
                "El manejo de edad inválida provocó una interrupción inesperada."
        );

        String consola = out.toString();

        boolean ok =
                consola.contains("Entrada inválida. Por favor, ingresa un número válido para la edad.") &&
                consola.contains("Valor inválido. La edad debe ser un número positivo mayor que cero.") &&
                consola.contains("Nombre: Venom") &&
                consola.contains("Edad: 22 años");

        assertTrue(ok,
                "El guardián de la edad no reaccionó adecuadamente ante valores inválidos o no permitió continuar con una edad correcta.");
    }


    // ---------------------------------------------------------
    // TEST 4: getHitDie (método auxiliar) devuelve el dado correcto por clase
    // ---------------------------------------------------------
    @Test
    @Order(4)
    @DisplayName("04 - getHitDie asigna el dado de golpe correcto para cada clase clave")
    void testGetHitDiePorClase() throws Exception {

        // Usamos reflexión para invocar getHitDie(Clase) ya que es privado.
        Method m = CharacterSheet.class.getDeclaredMethod("getHitDie", Clase.class);
        m.setAccessible(true);

        int dBarbaro = (int) m.invoke(null, Clase.BARBARO);
        int dPaladin = (int) m.invoke(null, Clase.PALADIN);
        int dCombatiente = (int) m.invoke(null, Clase.COMBATIENTE);
        int dClerigo = (int) m.invoke(null, Clase.CLERIGO);
        int dMago = (int) m.invoke(null, Clase.MAGO);
        int dBrujo = (int) m.invoke(null, Clase.BRUJO);

        boolean ok =
                dBarbaro == 12 &&
                dPaladin == 10 &&
                dCombatiente == 10 &&
                dClerigo == 8 &&
                dMago == 6 &&
                dBrujo == 6;

        assertTrue(ok,
                "El oráculo de dados no está alineado con las reglas: algunos dX asignados a las clases no coinciden con lo esperado.");
    }

    // =========================================================================
    // ✦ Epílogo (técnico) ✦
    // -------------------------------------------------------------------------
    //   Esta clase de prueba valida:
    // - El flujo completo de creación de personaje con atributos manuales
    //   y cálculo de vida mediante el máximo del dado.
    // - El flujo con atributos automáticos y puntos de vida basados en tirada.
    // - La robustez del manejo de entradas inválidas para la edad.
    // - La correcta asignación del dado de golpe por clase mediante getHitDie().
    //
    // En conjunto, CharacterSheetTest actúa como una prueba de integración
    // para el proceso de creación de personajes en consola, garantizando
    // que el sistema resista tanto elecciones válidas como errores de usuario.
    // =========================================================================

}