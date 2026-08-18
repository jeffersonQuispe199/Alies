package test;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import fabrica.Alien;

import static org.junit.jupiter.api.Assertions.*;

class AlienTest {

    private Alien alienPequeno; // Tamaño 8
    private Alien alienMediano; // Tamaño 15
    private Alien alienGrande;  // Tamaño 25

    @BeforeEach
    void setUp() {
        alienPequeno = new Alien(8, "Púrpura");
        alienMediano = new Alien(15, "Verde");
        alienGrande = new Alien(25, "Plateado");
    }

    @Test
    @DisplayName("Debe ajustar tamaños fuera de rango correctamente")
    void testAjusteLimitesTamanio() {
        Alien alienMenor = new Alien(1, "Gris");
        Alien alienMayor = new Alien(40, "Dorado");

        assertEquals(5, alienMenor.getTamanio(), "El tamaño inferior a 5 debe ajustarse a 5");
        assertEquals(30, alienMayor.getTamanio(), "El tamaño superior a 30 debe ajustarse a 30");
    }

    @Test
    @DisplayName("Debe calcular los precios base correctamente")
    void testCalculoPreciosBase() {
        // Alien mediano: tamaño 15
        assertEquals(3.0, alienMediano.getPrecioCuerpo(), 0.01);      // 15 * 0.20
        assertEquals(1.5, alienMediano.getPrecioExtremidad(), 0.01);  // 15 * 0.10
        assertEquals(0.75, alienMediano.getPrecioOjo(), 0.01);        // 15 * 0.05
    }

    @Test
    @DisplayName("Debe controlar el límite global de 10 extremidades (Brazos + Piernas)")
    void testRestriccionExtremidades() {
        assertTrue(alienMediano.agregarBrazos(6));
        assertTrue(alienMediano.agregarPiernas(4)); // Total: 10
        assertFalse(alienMediano.agregarBrazos(1), "No debería permitir agregar la extremidad 11");
        assertEquals(6, alienMediano.getNumeroBrazos());
        assertEquals(4, alienMediano.getNumeroPies());
    }

    @Test
    @DisplayName("Debe aplicar límites de ojos según el rango de tamaño")
    void testRestriccionesOjosPorTamanio() {
        // Pequeño (5 - 10 cm): máx 3
        assertTrue(alienPequeno.agregarOjos(3));
        assertFalse(alienPequeno.agregarOjos(1));

        // Mediano (>10 - 20 cm): máx 5
        assertTrue(alienMediano.agregarOjos(5));
        assertFalse(alienMediano.agregarOjos(1));

        // Grande (>20 - 30 cm): máx 7
        assertTrue(alienGrande.agregarOjos(7));
        assertFalse(alienGrande.agregarOjos(1));
    }

    @Test
    @DisplayName("Debe recalcular el precio total dinámicamente al agregar elementos")
    void testCalculoPrecioTotal() {
        // Alien grande: tamaño 25 -> Cuerpo: 5.0, Extremidad: 2.5, Ojo: 1.25
        assertEquals(5.0, alienGrande.getPrecioTotal(), 0.01);

        alienGrande.agregarBrazos(2); // + (2 * 2.5) = +5.0
        assertEquals(10.0, alienGrande.getPrecioTotal(), 0.01);

        alienGrande.agregarOjos(2);   // + (2 * 1.25) = +2.5
        assertEquals(12.5, alienGrande.getPrecioTotal(), 0.01);
    }
}