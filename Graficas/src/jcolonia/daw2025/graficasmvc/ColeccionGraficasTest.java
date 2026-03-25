package jcolonia.daw2025.graficasmvc;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias para el conjunto del modelo.
 * @author Unai Fernández López
 */
class ColeccionGraficasTest {

    @Test
    void testAñadirIncrementaContador() {
        ColeccionGraficas col = new ColeccionGraficas();
        int inicial = col.getLista().size();
        col.añadir(new TarjetaGrafica("Prueba", "Test", 100.0, 8));
        assertEquals(inicial + 1, col.getLista().size(), "La lista debe crecer al añadir");
    }

    @Test
    void testImportarNoFallaConListaVacia() {
        ColeccionGraficas col = new ColeccionGraficas();
        assertDoesNotThrow(() -> col.importarDesdeLista(new java.util.ArrayList<>()));
    }
}