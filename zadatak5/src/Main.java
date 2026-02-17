import java.util.Scanner;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Unesite OIB: ");
        String oib = sc.nextLine().trim();

        if (oib.length() != 11) {
            System.out.println("OIB nije valjan (mora imati 11 znamenki).");
            sc.close();
            return;
        }

        for (int i = 0; i < 11; i++) {
            if (!Character.isDigit(oib.charAt(i))) {
                System.out.println("OIB nije valjan (smije sadrzavati samo znamenke).");
                sc.close();
                return;
            }
        }

        int a = 10;
        for (int i = 0; i < 10; i++) {
            int broj = oib.charAt(i) - '0';

            a = a + broj;
            a = a % 10;
            if (a == 0) a = 10;

            a = (a * 2) % 11;
        }

        int kontrolna = 11 - a;
        if (kontrolna == 10) kontrolna = 0;

        int zadnja = oib.charAt(10) - '0';

        System.out.println(kontrolna == zadnja ? "OIB je valjan." : "OIB nije valjan.");
        sc.close();
    }
