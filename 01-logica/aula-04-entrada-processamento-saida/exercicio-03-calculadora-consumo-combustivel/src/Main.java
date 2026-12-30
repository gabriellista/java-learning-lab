import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        String nomeMotorista;
        String modeloVeiculo;
        double distanciaPercorrida;
        double listrosConsumidos;
        double precoCombustivel;
        Locale brasil = Locale.forLanguageTag("pt-BR");

        System.out.println("Nome do motorista: ");
        nomeMotorista = scanner.nextLine();
        System.out.println("Modelo do veiculo: ");
        modeloVeiculo = scanner.nextLine();

        System.out.println("Distancia percorrida: ");
        if (scanner.hasNextDouble()) {
            distanciaPercorrida = scanner.nextDouble();
        }else {
            System.out.println("Voce não digitou um numero!");
            return;
        }
        System.out.println("Quantidade de litros consumidos: ");
        if (scanner.hasNextDouble()){
            listrosConsumidos = scanner.nextDouble();
        }else {
            System.out.println("Voce não digitou um numero!");
            return;
        }
        System.out.println("Preço do Combustivel: ");
        if (scanner.hasNextDouble()){
            precoCombustivel = scanner.nextDouble();
        }else {
            System.out.println("Voce não digitou um numero!");
            return;
        }
        if (distanciaPercorrida > 0 && listrosConsumidos > 0 && precoCombustivel > 0){
            double consumoMedio = distanciaPercorrida / listrosConsumidos;
            double custoTotal = listrosConsumidos * precoCombustivel;
            System.out.println("========= RELATÓRIO DE VIAGEM =========");
            System.out.println("Motorista: " + nomeMotorista);
            System.out.println("Veículo: " + modeloVeiculo);
            System.out.printf(brasil,"Distância percorrida: %.2f km%n", distanciaPercorrida);
            System.out.printf(brasil,"Combustível:  %.2f L%n" , listrosConsumidos);
            System.out.printf(brasil, "Consumo médio: %.2f km/l%n", consumoMedio);
            System.out.printf(brasil,"Preço: R$ %.2f %n" , precoCombustivel);
            System.out.printf(brasil, "Custo total: R$ %.2f %n", custoTotal);
            System.out.println("========================================");
        }else {
            System.out.println("Calculo invalido!");
        }
        scanner.close();

    }
}