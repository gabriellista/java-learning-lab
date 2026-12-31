import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        int pedidosProcessados = 0;
        double totalDescontos = 0;
        double faturamentoTotal = 0;
        double recebimentosDinheiro = 0;
        double recebimentosCartao = 0;
        double recebimentosPix = 0;
        int pedidosAutorizados = 0;
        int pedidosRecusados = 0;
        int unidadesVendidas = 0;
        Locale brasil = Locale.forLanguageTag("pt-BR");

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {

            System.out.println("Nome :");
            String nomeCliente = scanner.nextLine();
            System.out.println("Código do produto: ");
            String codigoProduto = scanner.nextLine();
            System.out.println("Quantidade: ");
            String quantidadeDigitada = scanner.nextLine();
            System.out.println("Forma de pagamento: ");
            String pagamentoDigitado = scanner.nextLine();
            pedidosProcessados = pedidosProcessados + 1;

            if (nomeCliente.isBlank()) {
                pedidosRecusados = pedidosRecusados + 1;
                continue;
            }
            Scanner leitorQuantidade = new Scanner(quantidadeDigitada);
            if (!leitorQuantidade.hasNextInt()) {
                pedidosRecusados = pedidosRecusados + 1;
                continue;
            }
            int quantidadeSolicitada = leitorQuantidade.nextInt();

            if (leitorQuantidade.hasNext()){
            pedidosRecusados = pedidosRecusados + 1;
            continue;
        }
            if (quantidadeSolicitada <= 0){
                pedidosRecusados = pedidosRecusados +1;
                continue;
            }
            Scanner leitorPagamento = new Scanner(pagamentoDigitado);
            if (!leitorPagamento.hasNextInt()){
                pedidosRecusados = pedidosRecusados +1;
                continue;
            }
            int formaPagamento = leitorPagamento.nextInt();
            if (leitorPagamento.hasNext()){
                pedidosRecusados = pedidosRecusados + 1;
                continue;
            }
            if (formaPagamento != 1 && formaPagamento != 2 && formaPagamento != 3) {
                pedidosRecusados = pedidosRecusados + 1;
                continue;
            }
            String nomeProduto;
            double precoUnitario;
            if ("001".equals(codigoProduto)){
                nomeProduto = "Hamburguer";
                precoUnitario = 25.00;
            } else if ("002".equals(codigoProduto)) {
                nomeProduto = "Batata frita";
                precoUnitario = 15.00;
            } else if ("003".equals(codigoProduto)) {
                nomeProduto = "Refrigerante";
                precoUnitario = 8.00;
            } else if ("004".equals(codigoProduto)) {
                nomeProduto = "Combo completo";
                precoUnitario = 40.00;
            }else{
                pedidosRecusados = pedidosRecusados +1;
                continue;
            }
            pedidosAutorizados = pedidosAutorizados + 1;
            double valorBruto = quantidadeSolicitada * precoUnitario;
            double desconto = 0.0;
            if (valorBruto >= 100){
                desconto = valorBruto * 0.10;
            }
            double valorFinal = valorBruto - desconto;
            faturamentoTotal = faturamentoTotal + valorFinal;
            totalDescontos = totalDescontos + desconto;
            unidadesVendidas = unidadesVendidas + quantidadeSolicitada;

            if (formaPagamento == 1){
                recebimentosDinheiro = recebimentosDinheiro + valorFinal;
            } else if (formaPagamento == 2) {
                recebimentosCartao = recebimentosCartao + valorFinal;
            }else {
                recebimentosPix = recebimentosPix + valorFinal;
            }
        }
        System.out.println("========== RELATÓRIO DO TURNO ==========");

        System.out.println("Pedidos processados: " + pedidosProcessados);
        System.out.println("Pedidos autorizados: " + pedidosAutorizados);
        System.out.println("Pedidos recusados: " + pedidosRecusados);
        System.out.println("Unidades vendidas: " + unidadesVendidas);
        System.out.printf(brasil,"Total de descontos: R$ %,.2f%n", totalDescontos);
        System.out.printf(brasil,"Faturamento total: R$ %,.2f%n", faturamentoTotal);
        System.out.printf(brasil,"Recebimento em dinheiro: R$ %,.2f%n", recebimentosDinheiro);
        System.out.printf(brasil,"Recebimento em cartão: R$ %,.2f%n", recebimentosCartao);
        System.out.printf(brasil,"Recebimento em Pix: R$ %,.2f%n", recebimentosPix);

        System.out.println("========================================");
    }
}