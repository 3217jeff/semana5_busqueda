import java.util.Arrays;
import java.util.Random;

public class semana5_busqueda {

    // ==========================
    // Búsqueda Lineal
    // ==========================
    public static int busquedaLineal(int[] arr, int valor) {
        int comparaciones = 0;
        for (int i = 0; i < arr.length; i++) {
            comparaciones++;
            if (arr[i] == valor) {
                System.out.println("Búsqueda Lineal -> Encontrado en índice " + i +
                        " con " + comparaciones + " comparaciones.");
                return i;
            }
        }
        System.out.println("Búsqueda Lineal -> No encontrado, comparaciones: " + comparaciones);
        return -1;
    }

    // ==========================
    // Búsqueda Binaria
    // ==========================
    public static int busquedaBinaria(int[] arr, int valor) {
        int comparaciones = 0;
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {
            comparaciones++;
            int medio = (inicio + fin) / 2;

            if (arr[medio] == valor) {
                System.out.println("Búsqueda Binaria -> Encontrado en índice " + medio +
                        " con " + comparaciones + " comparaciones.");
                return medio;
            } else if (arr[medio] < valor) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        System.out.println("Búsqueda Binaria -> No encontrado tras " + comparaciones +
                " comparaciones (último rango: inicio=" + inicio + ", fin=" + fin + ")");
        return -1;
    }

    // ==========================
    // Main
    // ==========================
    public static void main(String[] args) {
        Random random = new Random();
        int[] numeros = new int[20];

        // Generar arreglo aleatorio
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(500) + 1; // números entre 1 y 500
        }

        System.out.println("Arreglo generado:");
        System.out.println(Arrays.toString(numeros));

        // Número que sí está
        int valorExistente = numeros[random.nextInt(numeros.length)];
        // Número que no está (500+1=501 seguro que no aparece)
        int valorNoExistente = 501;

        System.out.println("\n🔎 Buscando valor existente: " + valorExistente);
        busquedaLineal(numeros, valorExistente);

        // Para la binaria necesitamos el arreglo ordenado
        int[] numerosOrdenados = Arrays.copyOf(numeros, numeros.length);
        Arrays.sort(numerosOrdenados);
        System.out.println("Arreglo ordenado:");
        System.out.println(Arrays.toString(numerosOrdenados));
        busquedaBinaria(numerosOrdenados, valorExistente);

        System.out.println("\n🔎 Buscando valor NO existente: " + valorNoExistente);
        busquedaLineal(numeros, valorNoExistente);
        busquedaBinaria(numerosOrdenados, valorNoExistente);
    }
}
