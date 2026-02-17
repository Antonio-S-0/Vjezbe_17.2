import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesite temperaturu:");
        double c = sc.nextDouble();
        double f = (c*(9.0 / 5.0)) + 32;
        double k = c + 273.15;
        System.out.println("Fahrenheit:" + f);
        System.out.println("Kelvin:" + k);
        sc.close();
    }
}
