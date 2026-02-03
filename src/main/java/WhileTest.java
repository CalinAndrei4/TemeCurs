public class WhileTest {

    public static void main(String[] args) {

        int baterie1 = 10;
        while (baterie1 > 0) {
            System.out.println("Telefonul funcționează. Baterie: " + baterie1 + "%");
            baterie1--; // Scădem bateria (FOARTE IMPORTANT pentru a evita bucla infinită)
            // baterie1 = baterie1 -1 <=> baterie1--
        }
        System.out.println("Telefon închis.");


        int baterie2 = 0;
        while (baterie2 <= 100) {
            System.out.println("Telefonul se alimenteaza de la retea/priza. Baterie: " + baterie2 + "%");
            baterie2++; // Crestem bateria (FOARTE IMPORTANT pentru a evita bucla infinită)
            // baterie2 = baterie2 + 1 <=> baterie2++
        }
        System.out.println("Telefon închis.");
    }
}
