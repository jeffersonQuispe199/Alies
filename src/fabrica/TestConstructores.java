package fabrica;

public class TestConstructores {
	public static void main(String[] args) {
        // Alien 1: Tamaño dentro de límites, con extremidades y ojos válidos
        System.out.println("--- PRUEBA 1: ALIEN ESTÁNDAR ---");
        Alien alien1 = new Alien(15, "Verde Metálico");
        alien1.agregarBrazos(4);
        alien1.agregarPiernas(2);
        alien1.agregarOjos(3);
        alien1.imprimir();

        // Alien 2: Tamaño fuera de límite inferior (debe ajustarse a 5)
        System.out.println("--- PRUEBA 2: AJUSTE DE TAMAÑO MÍNIMO (2 cm -> 5 cm) ---");
        Alien alien2 = new Alien(2, "Azul Neón");
        alien2.imprimir();

        // Alien 3: Tamaño fuera de límite superior (debe ajustarse a 30)
        System.out.println("--- PRUEBA 3: AJUSTE DE TAMAÑO MÁXIMO (50 cm -> 30 cm) ---");
        Alien alien3 = new Alien(50, "Rojo Carmesí");
        alien3.imprimir();
    }
}
