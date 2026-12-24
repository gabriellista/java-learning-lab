import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

      String produto = "teclado";
      int codigoIdentificacao = 001;
      double preco = 150.00;
      int unidades = 10;
      int pedido ;
      int codigodeCompra;

      Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o codigo do produto: ");
        codigodeCompra = scanner.nextInt();
        System.out.println("Digite a quantidade que quer comprar: ");
        pedido = scanner.nextInt();

        if (codigoIdentificacao != codigodeCompra) {
            System.out.println("O código digitado não existe.");
        }else if (pedido <= 0){
            System.out.println("A quantidade solicitada deve ser positiva");
        }else if(pedido > unidades) {
            System.out.println("A quantidade em estoque é insuficiente");
        }else {
            System.out.println("Compra autorizada!");
            double valorBruto = pedido * preco;
            double desconto = 0.0;
            if (valorBruto >= 300.00) {
                desconto = valorBruto * 0.10;
            }
                double valorPagar = valorBruto - desconto;
                System.out.println("Valor bruto: " + valorBruto);
            System.out.println("Desconto: " + desconto);
                System.out.println("Valor a pagar: " + valorPagar);
            unidades = unidades - pedido;
            System.out.println("Total de unidades em estoque: " + unidades);

        }
        scanner.close();

        }
    }


