
public class Main {
    public static void main(String[] args) {

        int a = 7;
        int b = 2;

        double resultado1 = a / b;
        double resultado2 = (double) a / b;
        double resultado3 = (double) (a / b);

        double valor = 19.95;
        int resultado4 = (int) valor;

        String texto = "150";
        int resultado5 = Integer.parseInt(texto) + 50;

        System.out.println(resultado1);
        System.out.println(resultado2);
        System.out.println(resultado3);
        System.out.println(resultado4);
        System.out.println(resultado5);
    }
}
