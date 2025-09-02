public class NumeroPrimo {

    public static boolean ehPrimo(int numero) {
        if (numero <= 1) { 
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) { 
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("--- Número é Primo ---");
        System.out.println("O número 7 é primo? " + ehPrimo(7));   
        System.out.println("O número 10 é primo? " + ehPrimo(10));
        System.out.println("O número 2 é primo? " + ehPrimo(2));   
        System.out.println("O número 1 é primo? " + ehPrimo(1));   
    }
}