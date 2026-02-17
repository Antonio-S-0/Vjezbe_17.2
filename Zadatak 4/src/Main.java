import java.util.Scanner;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Koliko brojeva zelite unijeti? ");
        int n = sc.nextInt();

        int[] brojevi = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Unesite broj: ");
            brojevi[i] = sc.nextInt();
        }

        int najmanji = brojevi[0];
        int najveci = brojevi[0];

        for (int i = 1; i < n; i++) {
            if (brojevi[i] < najmanji) {
                najmanji = brojevi[i];
            }
            if (brojevi[i] > najveci) {
                najveci = brojevi[i];
            }
        }

        System.out.println("Najmanji broj: " + najmanji);
        System.out.println("Najveci broj: " + najveci);

        sc.close();
    }
