package fabrica;

public class Alien {
	private int tamanio;
    private String color;
    private int numeroOjos;
    private int numeroBrazos;
    private int numeroPies;
    private double precioExtremidad;
    private double precioOjo;
    private double precioCuerpo;
    private double precioTotal;

    // Constructor
    public Alien(int tamanio, String color) {
        // Validaciones de tamaño (entre 5 cm y 30 cm)
        if (tamanio < 5) {
            this.tamanio = 5;
        } else if (tamanio > 30) {
            this.tamanio = 30;
        } else {
            this.tamanio = tamanio;
        }

        this.color = color;
        this.numeroOjos = 0;
        this.numeroBrazos = 0;
        this.numeroPies = 0;
        this.precioTotal = 0.0;

        // Cálculo de precios base según el tamaño
        this.precioCuerpo = this.tamanio * 0.20;
        this.precioExtremidad = this.tamanio * 0.10;
        this.precioOjo = this.tamanio * 0.05;

        // Inicializar el precio total
        calcularPrecioTotal();
    }

    // Métodos Getters
    public int getTamanio() { return tamanio; }
    public String getColor() { return color; }
    public int getNumeroOjos() { return numeroOjos; }
    public int getNumeroBrazos() { return numeroBrazos; }
    public int getNumeroPies() { return numeroPies; }
    public double getPrecioExtremidad() { return precioExtremidad; }
    public double getPrecioOjo() { return precioOjo; }
    public double getPrecioCuerpo() { return precioCuerpo; }
    public double getPrecioTotal() { return precioTotal; }

    // Métodos de lógica de negocio (Extremidades)
    public boolean agregarBrazos(int cantidad) {
        if (cantidad <= 0) return false;
        if ((this.numeroBrazos + this.numeroPies + cantidad) > 10) {
            return false;
        }
        this.numeroBrazos += cantidad;
        calcularPrecioTotal();
        return true;
    }

    public boolean agregarPiernas(int cantidad) {
        if (cantidad <= 0) return false;
        if ((this.numeroBrazos + this.numeroPies + cantidad) > 10) {
            return false;
        }
        this.numeroPies += cantidad;
        calcularPrecioTotal();
        return true;
    }

    // Métodos de lógica de negocio (Ojos)
    public boolean agregarOjos(int cantidad) {
        if (cantidad <= 0) return false;
        int maxOjosPermitidos = obtenerMaximoOjos();

        if ((this.numeroOjos + cantidad) > maxOjosPermitidos) {
            return false;
        }
        this.numeroOjos += cantidad;
        calcularPrecioTotal();
        return true;
    }

    private int obtenerMaximoOjos() {
        if (this.tamanio <= 10) {
            return 3;
        } else if (this.tamanio <= 20) {
            return 5;
        } else {
            return 7;
        }
    }

    // Cálculo del precio total
    private void calcularPrecioTotal() {
        int totalExtremidades = this.numeroBrazos + this.numeroPies;
        this.precioTotal = this.precioCuerpo 
                + (totalExtremidades * this.precioExtremidad) 
                + (this.numeroOjos * this.precioOjo);
    }

    // Método para imprimir consola
    public void imprimir() {
        System.out.println("==========================================");
        System.out.println("           FÁBRICA DE ALIENS              ");
        System.out.println("==========================================");
        System.out.println("Tamaño           : " + tamanio + " cm");
        System.out.println("Color            : " + color);
        System.out.println("Nº Ojos          : " + numeroOjos);
        System.out.println("Nº Brazos        : " + numeroBrazos);
        System.out.println("Nº Piernas       : " + numeroPies);
        System.out.println("------------------------------------------");
        System.out.printf("Precio Cuerpo    : $%.2f%n", precioCuerpo);
        System.out.printf("Precio/Extremidad: $%.2f%n", precioExtremidad);
        System.out.printf("Precio/Ojo       : $%.2f%n", precioOjo);
        System.out.printf("PRECIO TOTAL     : $%.2f%n", precioTotal);
        System.out.println("==========================================\n");
    }
}
