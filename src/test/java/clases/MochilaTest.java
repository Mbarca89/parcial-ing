package clases;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MochilaTest {

    private static Mochila mochila;

    @BeforeAll
    static void iniciarPruebas() {
        mochila = new Mochila();
        System.out.println("######### Pruebas de mochila #########");
    }

    @BeforeEach
    void prepararPrueba(TestInfo testInfo) {
        mochila = new Mochila();
        System.out.println("- Ejecutando: " + testInfo.getDisplayName());
    }

    @AfterEach
    void finalizarPrueba() {
        System.out.println("Prueba finalizada");
    }

    @AfterAll
    static void finalizarPruebas() {

        System.out.println("######### Las pruebas de mochila terminaron #########");
        System.out.println("-----------------------------------------------------");
    }


    @Test
    @DisplayName("Al guardar 3 objetos en una mochila vacia, deberia quedar llena")
    void testGuardarTresObjetosEnMochilaVacia() {
        assertTrue(mochila.guardar(new Comida("Manzana")));
        assertTrue(mochila.guardar(new Comida("Pan")));
        assertTrue(mochila.guardar(new Comida("Pocion")));

        assertEquals(3, mochila.cantidadObjetos());
        assertTrue(mochila.estaLlena());
    }

    @Test
    @DisplayName("Al intentar guardar un cuarto objeto, la mochila deberia rechazarlo")
    void testRechazarCuartoObjetoEnMochilaLlena() {
        llenarMochila();

        boolean guardado = mochila.guardar(new Comida("Cuarto objeto"));

        assertFalse(guardado);
        assertEquals(3, mochila.cantidadObjetos());
    }

    @Test
    @DisplayName("Al ampliar la capacidad a 4, deberia permitir guardar un cuarto objeto")
    void testGuardarMasObjetosAlAmpliarMochila() {
        llenarMochila();

        mochila.ampliarCapacidad(4);
        boolean guardado = mochila.guardar(new Comida("Cuarto objeto"));

        assertTrue(guardado);
        assertEquals(4, mochila.getCapacidad());
        assertEquals(4, mochila.cantidadObjetos());
        assertTrue(mochila.estaLlena());
    }

    private void llenarMochila() {
        mochila.guardar(new Comida("Manzana"));
        mochila.guardar(new Comida("Pan"));
        mochila.guardar(new Comida("Pocion"));
    }
}
