package EJERCICIO18;

import java.sql.SQLOutput;

public class buscarElemento {

    // Función recursiva para buscar elemento en arreglo
    public static boolean buscarEnLista(int[] lista, int elemento, int indice) {
        if (indice >= lista.length) {
            return false;
        }
        if (lista[indice] == elemento) {
            return true;
        }
        return buscarEnLista(lista, elemento, indice + 1);
    }

    // Método auxiliar para iniciar la búsqueda
    public static boolean buscar(int[] lista, int elemento) {
        return buscarEnLista(lista, elemento, 0);
    }

    public static void main(String[] args) {
        int[] numeros = {5, 2, 8, 1, 9, 3};
        
        System.out.println("¿Está el 10? " + buscar(numeros, 10));
        System.out.println("¿Está el 7? " + buscar(numeros, 7));
        System.out.println("¿Está el 1? " + buscar(numeros, 1));
        System.out.println("¿Está el 5? " + buscar(numeros, 5));
    }
}
