package test;

import org.junit.jupiter.api.Test;

import fabrica.Alien;

import static org.junit.jupiter.api.Assertions.*;

class AlienIATest {

    @Test
    void testValoresInicialesSinOjosNiExtremidades() {
        Alien alien = new Alien(10, "Negro");
        assertEquals(0, alien.getNumeroBrazos());
        assertEquals(0, alien.getNumeroPies());
        assertEquals(0, alien.getNumeroOjos());
        assertEquals(2.0, alien.getPrecioTotal(), 0.001);
    }

    @Test
    void testAgregarCantidadInvalidaNegativaOCero() {
        Alien alien = new Alien(12, "Blanco");
        assertFalse(alien.agregarBrazos(-1));
        assertFalse(alien.agregarPiernas(0));
        assertFalse(alien.agregarOjos(-5));
        assertEquals(0, alien.getNumeroBrazos());
        assertEquals(0, alien.getNumeroPies());
        assertEquals(0, alien.getNumeroOjos());
    }

    @Test
    void testCasoLimiteOjosEnRangoExacto10cm() {
        Alien alien10 = new Alien(10, "Amarillo");
        assertTrue(alien10.agregarOjos(3));
        assertFalse(alien10.agregarOjos(1)); // 10cm no debe permitir más de 3 ojos
    }

    @Test
    void testCasoLimiteOjosEnRangoExacto20cm() {
        Alien alien20 = new Alien(20, "Naranja");
        assertTrue(alien20.agregarOjos(5));
        assertFalse(alien20.agregarOjos(1)); // 20cm no debe permitir más de 5 ojos
    }
}