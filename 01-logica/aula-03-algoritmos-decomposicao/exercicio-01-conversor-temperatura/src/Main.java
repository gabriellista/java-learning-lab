import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        double F;
        double K;
        double C;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Temperatura em graus Celsius: ");
        C = scanner.nextDouble();
       F= C* (9.0 / 5) + 32;
        K = C + 273.15;

        System.out.println("A temperatura em F =  " + F);
        System.out.println("A temperatura em K = " + K);
        }
    }
