public class Algoritmos {

    public static int somatorio(int[] numeros) {
        int soma = 0;
        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i]; 
        }
        return soma;
    }

    public static void main(String[] args) {
        // ... (código anterior para ehPrimo) ...

        System.out.println("\n--- Somatório ---");
        int[] meuArray = {1, 2, 3, 4, 5};
        System.out.println("Somatório de [1, 2, 3, 4, 5] é: " + somatorio(meuArray)); 
        int[] outroArray = {10, 20, 30};
        System.out.println("Somatório de [10, 20, 30] é: " + somatorio(outroArray)); 
    }
}