import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int vendaAutorizada = 0;
        int vendaRecusada = 0;
        int produtoVendido = 0;
        int estoqueRestante = 10;
        int codigoProduto = 001;
        int codigoCompra;
        int quantidadeSolicitada;
        double faturamentoTotal = 0;
        double preco = 150.0;
        double valorBruto;
        double valorCompra;

        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {


            System.out.print("Codigo da compra: ");
            codigoCompra = scanner.nextInt();
            System.out.println("Quantidade solicitada: ");
            quantidadeSolicitada = scanner.nextInt();

            if (codigoProduto == codigoCompra && quantidadeSolicitada <= estoqueRestante && quantidadeSolicitada > 0) {
                vendaAutorizada = vendaAutorizada + 1;
                valorBruto = quantidadeSolicitada * preco;
                estoqueRestante = estoqueRestante - quantidadeSolicitada;
                double desconto = 0.0;
                produtoVendido = produtoVendido + quantidadeSolicitada;
                if (valorBruto >= 300) desconto = valorBruto * 0.10;
                double valorFinal = valorBruto - desconto;
                faturamentoTotal = faturamentoTotal + valorFinal;
            } else {
                vendaRecusada = vendaRecusada + 1;
            }

        }
        System.out.println("Venda autorizada " + vendaAutorizada);
        System.out.println("Venda recusada " + vendaRecusada);
        System.out.println("Produto vendido " + produtoVendido);
        System.out.println("Faturamento total: " + faturamentoTotal);
        System.out.println("Estatoque restante: " + estoqueRestante);

        scanner.close();
    }
}

