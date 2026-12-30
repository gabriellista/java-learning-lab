import java.util.Scanner;
import java.util.Locale;


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String codigodeIdentificacao;
        String nomeProduto;
        double preco;
        int quantidadeEstoque;
        Locale brasil = Locale.forLanguageTag("pt-BR");

        int cadastrosValidos = 0;
        int cadastrosInvalidos = 0;
        int totaldeUnidadesCadastradas = 0;
        double valorTotalProdutosEstoque = 0;

        for (int i = 0; i < 5; i++) {

            System.out.println("Codigo de identificação: ");
            codigodeIdentificacao = scanner.nextLine();
            System.out.println("Nome do produto: ");
            nomeProduto = scanner.nextLine();
            System.out.println("Qual o preço do produto: ");
            preco = scanner.nextDouble();
            System.out.println("Quantidade de produtos em estoque: ");
            quantidadeEstoque = scanner.nextInt();
            scanner.nextLine();

            if (!nomeProduto.isBlank() && !codigodeIdentificacao.isBlank() && preco > 0 && quantidadeEstoque >= 0){
                cadastrosValidos = cadastrosValidos + 1;
                totaldeUnidadesCadastradas = totaldeUnidadesCadastradas + quantidadeEstoque;
                valorTotalProdutosEstoque= valorTotalProdutosEstoque + (quantidadeEstoque * preco);
            }else {
                cadastrosInvalidos = cadastrosInvalidos + 1;
            }
        }
        System.out.println("Quantidade de cadastros válidos: " + cadastrosValidos);
        System.out.println("Quantidade de cadastros inválidos: " + cadastrosInvalidos);
        System.out.println("Quantidade total de unidades cadastradas: " + totaldeUnidadesCadastradas);
        System.out.printf(brasil,"Valor total dos produtos em estoque: R$ %,.2f%n", valorTotalProdutosEstoque);
    }
}