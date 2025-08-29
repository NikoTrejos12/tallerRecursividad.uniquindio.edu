package EJERCICIO13;

public class coversionDecimal {

    // Función recursiva para convertir decimal a binario
    public static String decimalABinario(int numero) {
        if (numero == 0) {
            return "0";
        }
        if (numero == 1) {
            return "1";
        }
        return decimalABinario(numero / 2) + (numero % 2);
        //se tiene un numero decimal que se divide por dos si es 42/2=21 y se saca su residuo que seria 0
        //si es 21/2=10 y si residuo seria 1 aho estan los binarios 000 y 1111 que son el residiuo de cada division
    }

    public static void main(String[] args) {
        int numeroDecimal = 10;
        String binario = decimalABinario(numeroDecimal);
        System.out.println("El número " + numeroDecimal + " en binario es: " + binario);
        
        // Más ejemplos
        System.out.println("50 en binario: " + decimalABinario(50));
        System.out.println("8 en binario: " + decimalABinario(8));
        System.out.println("15 en binario: " + decimalABinario(15));
    }
}
