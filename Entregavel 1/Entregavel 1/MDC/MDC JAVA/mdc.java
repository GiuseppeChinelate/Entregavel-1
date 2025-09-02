public class Algoritmos {

    public static int mdc(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {

        System.out.println("\n--- Máximo Divisor Comum (MDC) ---");
        System.out.println("MDC de (48, 18): " + mdc(48, 18));   
        System.out.println("MDC de (101, 103): " + mdc(101, 103)); 
    }
}