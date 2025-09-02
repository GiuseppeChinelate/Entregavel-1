import java.util.Arrays;

public class Algoritmos {

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; 
        int i = (low - 1); 

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        System.out.println("\n--- Ordenação (Quicksort) ---");
        int[] arrayDesordenado = {9, 2, 5, 1, 7, 3, 8, 4, 6};
        System.out.println("Array desordenado: " + Arrays.toString(arrayDesordenado));
        quickSort(arrayDesordenado, 0, arrayDesordenado.length - 1);
        System.out.println("Array ordenado:    " + Arrays.toString(arrayDesordenado));

        int[] arrayPequeno = {5, 2, 8, 1};
        System.out.println("Array desordenado: " + Arrays.toString(arrayPequeno));
        quickSort(arrayPequeno, 0, arrayPequeno.length - 1);
        System.out.println("Array ordenado:    " + Arrays.toString(arrayPequeno)); 
    }
}