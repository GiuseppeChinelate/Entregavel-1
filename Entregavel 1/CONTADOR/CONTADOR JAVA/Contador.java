import java.util.Arrays;

public class Contador {

    public static int contarNoIntervalo(int[] conjuntoDados, int limiteSuperiorN) {
        if (conjuntoDados.length == 0) {
            return 0;
        }

        int primeiroDado = conjuntoDados[0];
        int contador = 0;

        int inicioIntervalo = Math.min(primeiroDado, limiteSuperiorN);
        int fimIntervalo = Math.max(primeiroDado, limiteSuperiorN);

        for (int i = 0; i < conjuntoDados.length; i++) {
            int valorAtual = conjuntoDados[i];
            if (valorAtual >= inicioIntervalo && valorAtual <= fimIntervalo) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {

        System.out.println("\n--- Contagem no Intervalo Específico ---");
        int[] dados1 = {10, 2, 15, 7, 10, 30, 5, 20};
        int n1 = 20; 
        System.out.println("Conjunto: " + Arrays.toString(dados1) + ", Primeiro dado: " + dados1[0] + ", Limite N: " + n1);
        System.out.println("Contagem entre " + dados1[0] + " e " + n1 + ": " + contarNoIntervalo(dados1, n1)); 

        int[] dados2 = {5, 1, 3, 6, 8, 2};
        int n2 = 4; 
        System.out.println("Conjunto: " + Arrays.toString(dados2) + ", Primeiro dado: " + dados2[0] + ", Limite N: " + n2);
        System.out.println("Contagem entre " + dados2[0] + " e " + n2 + ": " + contarNoIntervalo(dados2, n2)); 
        int[] dados3 = {20, 5, 10, 25, 18, 3};
        int n3 = 10;
        System.out.println("Conjunto: " + Arrays.toString(dados3) + ", Primeiro dado: " + dados3[0] + ", Limite N: " + n3);
        System.out.println("Contagem entre " + dados3[0] + " e " + n3 + ": " + contarNoIntervalo(dados3, n3)); 
}
}