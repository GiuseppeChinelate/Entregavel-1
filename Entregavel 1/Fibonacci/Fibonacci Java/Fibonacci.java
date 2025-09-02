import java.util.ArrayList;
import java.util.List;

public class Fibonacci {

    public static List<Integer> fibonacci(int n) {
        List<Integer> sequencia = new ArrayList<>();
        if (n <= 0) {
            return sequencia;
        } else if (n == 1) {
            sequencia.add(0);
            return sequencia;
        }

        sequencia.add(0);
        sequencia.add(1);
        while (sequencia.size() < n) {
            int proximoTermo = sequencia.get(sequencia.size() - 1) + sequencia.get(sequencia.size() - 2);
            sequencia.add(proximoTermo);
        }
        return sequencia; 
    }

    public static void main(String[] args) {

        System.out.println("\n--- Fibonacci ---");
        System.out.println("Sequência Fibonacci até N=5: " + fibonacci(5)); 
        System.out.println("Sequência Fibonacci até N=8: " + fibonacci(8)); 
    }
}