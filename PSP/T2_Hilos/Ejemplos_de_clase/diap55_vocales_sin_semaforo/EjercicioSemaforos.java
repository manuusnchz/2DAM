// Ejercicio 4 SIN semáforo y con un texto muy largo: así se ve la condición de carrera.
// Con la frase corta de la diapositiva casi siempre sale 22 (los hilos no llegan a coincidir).
public class EjercicioSemaforos {
    static String cadena;
    static int cantidad = 0;

    static class Contador extends Thread {
        char letra;

        Contador(char l) {
            letra = l;
        }

        @Override
        public void run() {
            for (int i = 0; i < cadena.length(); i++) {
                if (cadena.charAt(i) == letra) {
                    cantidad++;     // sección crítica SIN proteger
                }
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {
        // la frase de la diapositiva (22 vocales) repetida 100.000 veces
        cadena = ("en un lugar de la mancha "
            + "de cuyo nombre no quiero acordarme").repeat(100000);
        Contador[] contadores = {
            new Contador('a'), new Contador('e'),
            new Contador('i'), new Contador('o'),
            new Contador('u')
        };
        for (Contador c : contadores) {
            c.start();
        }
        for (Contador c : contadores) {
            c.join();
        }
        System.out.println("Se han encontrado " + cantidad
                + " vocales (deberían ser 2200000)");
    }
}
