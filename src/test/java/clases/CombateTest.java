package clases;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CombateTest {

    private static Heroe heroe;
    private static Enemigo enemigo;

    @BeforeAll
    static void iniciarPruebas() {
        heroe = crearHeroe(0);
        enemigo = crearEnemigo(0);
        System.out.println("#########Pruebas de combate#########");
    }

    @BeforeEach
    void mostrarPruebaActual(TestInfo testInfo) {
        String nombreMetodo = testInfo.getTestMethod()
                .map(method -> method.getName())
                .orElse("prueba desconocida");
        System.out.println("- Ejecutando: " + nombreMetodo);
    }

    @AfterEach
    void finalizarPrueba() {
        System.out.println("Prueba finalizada");
    }

    @AfterAll
    static void finalizarPruebas() {
        System.out.println("######### Las pruebas de combate terminaron #########");
        System.out.println("-----------------------------------------------------");
    }

    @ParameterizedTest(name = "Caso {index}: ofensiva={0}, vida inicial={1}, vida esperada={2}")
    @CsvSource({
            "30, 100, 70, false",
            "100, 100, 0, true",
            "150, 100, 0, true"
    })
    void testAtacarEnemigo(int ofensiva, int vidaInicial,
                           int vidaEsperada, boolean muertoEsperado) {
        heroe = crearHeroe(ofensiva);
        enemigo = crearEnemigo(vidaInicial);

        heroe.atacar(enemigo);

        assertEquals(vidaEsperada, enemigo.getVida());
        assertEquals(muertoEsperado, enemigo.estaMuerto());
    }

    private static Heroe crearHeroe(int capacidadOfensiva) {
        return new Heroe(0, 0, 10, 10, "heroe.png",
                100, 100, 1, capacidadOfensiva);
    }

    private static Enemigo crearEnemigo(int vida) {
        return new Enemigo(0, 0, 10, 10, "enemigo.png",
                vida, 100, 1, 10);
    }
}
