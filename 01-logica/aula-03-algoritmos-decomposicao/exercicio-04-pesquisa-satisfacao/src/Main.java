import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        int validas = 0;
        int invalidas = 0;
        int satisfeitos = 0;
        int insatisfeitos = 0;
        double soma = 0;

        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {
            System.out.println("Nota de avaliação do cliente " + i +  " :");
            int nota = scanner.nextInt();
            if (nota >= 0 && nota <= 10) {
                validas = validas + 1;
                soma = soma + nota;
                if (nota >= 7) {
                    satisfeitos = satisfeitos + 1;
                } else {
                    insatisfeitos = insatisfeitos + 1;
                }

            } else {
                invalidas = invalidas + 1;
            }

        }if (validas <= 0){
            System.out.println("Todas as avaliações foram inválidas!");
        }else {
            double media = soma / validas;
            System.out.println("Média: " + media);
        }
        System.out.println("Validas: " + validas);
        System.out.println("Invalidas: " + invalidas);
        System.out.println("Satisfeitas: " + satisfeitos);
        System.out.println("Insatisfeitas: " + insatisfeitos);

        scanner.close();
    }

}