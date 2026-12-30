import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int idade;
        String nomeCompleto;
        double altura;
        String email;
        String cidade;

        System.out.println("Digite a sua idade: ");
        idade = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Digite o seu nome Completo: ");
        nomeCompleto = scanner.nextLine();
        System.out.println("Digite sua altura: ");
        altura = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Digite seu email: ");
        email = scanner.nextLine();
        System.out.println("Digite a sua cidade: ");
        cidade = scanner.nextLine();

        System.out.println("idade: " + idade);
        System.out.println("Nome: " + nomeCompleto);
        System.out.println("A sua altura é de : " + altura);
        System.out.println("Seu email é : " + email);
        System.out.println("Voce é de : " + cidade);


    }
}