public class SumaNumerelor {

   public static void main(String[] args) {
        // ===== Tema 2: Suma Numerelor =====
        int suma = 0;

        for (int i = 1; i <= 100; i++) {
            suma += i;
        }

        System.out.println("Suma primelor 100 de numere este: " + suma);
    }
}
