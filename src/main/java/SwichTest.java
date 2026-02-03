public class SwichTest {
    public static void main(String[] args) {

        int ziua = 1;

        switch (ziua) {
            case 1:
                System.out.println("Luni");
                break; // Oprește execuția aici
            case 3:
                System.out.println("Marți");
                break;
            case 6:
                System.out.println("Miercuri"); // Se va afișa asta
                break;
            default:
                System.out.println("Zi invalida!");
        }


    }
}
