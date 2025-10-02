import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {
        // Prueba del metodo esPar
        System.out.println("8 es par? " + Algoritmos.esPar(8));
        System.out.println("9 es par? " + Algoritmos.esPar(9));

        // Prueba del metodo esPrimo
        System.out.println("7 es primo? " + Algoritmos.esPrimo(7));
        System.out.println("12 es primo? " + Algoritmos.esPrimo(12));

        // Prueba del metodo stringEnReversa
        String texto = "Hola Mundo";
        System.out.println("Texto en reversa: " + Algoritmos.stringEnReversa(texto));

        // Prueba del metodo esPalindromo
        String palabra1 = "Anita lava la tina";
        String palabra2 = "Hola";
        System.out.println("'" + palabra1 + "' es palindromo? " + Algoritmos.esPalindromo(palabra1));
        System.out.println("'" + palabra2 + "' es palindromo? " + Algoritmos.esPalindromo(palabra2));

        // Prueba del metodo secuenciaFizzBuzz
        System.out.println("Secuencia FizzBuzz hasta el numero 15:");
        Algoritmos.secuenciaFizzBuzz(15);
    }
}
