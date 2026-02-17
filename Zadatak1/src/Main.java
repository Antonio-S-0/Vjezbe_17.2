import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Unesite duljinu: ");
        double duljina = sc.nextDouble();

        System.out.println("Unesite sirinu: ");
        double sirina = sc.nextDouble();

        double povrsina = sirina * duljina;

        System.out.println("Povrsina je: " + povrsina);
    sc.close();
    }
}
