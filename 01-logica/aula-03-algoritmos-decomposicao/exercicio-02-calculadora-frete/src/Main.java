import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        double valorCompra;
        double frete;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Valor da compra: ");
        valorCompra = scanner.nextDouble();

        if (valorCompra <= 0){
            System.out.println("Compra Rejeitada!");
            scanner.close();
            return;
        } else if (valorCompra < 100 ) {
            frete = 20;
        } else if (valorCompra < 300) {
            frete = 10;
        }else{
            frete = 0;
        }
        double valorTotal = valorCompra + frete;
        System.out.printf(Locale.US, "Valor da compra: R$ %.2f%n", valorCompra);
        System.out.printf(Locale.US, "Valor do frete: R$ %.2f%n", frete);
        System.out.printf(Locale.US, "Valor total: R$ %.2f%n", valorTotal);

        scanner.close();
    }
}