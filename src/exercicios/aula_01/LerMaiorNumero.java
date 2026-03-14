import java.util.Scanner;
public class LerMaiorNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Digite o primeiro valor: ");
        int a = scanner.nextInt();

        System.out.printf("Digite o segundo valor: ");
        int b = scanner.nextInt();

        System.out.printf("Digite o terceiro valor: ");
        int c = scanner.nextInt();
        System.out.println("########------------########");

        if ( a > b && a > c ) {
            System.out.println("O maior número é: " + a);
            if (b > c) {
                System.out.println("O segundo maior número é: " + b);
                System.out.println("O menor número é: " + c);
            } else {
                System.out.println("O segundo maior número é: " + c);
                System.out.println("O menor número é: " + b);
            }
        }

        else if ( b > a && b > c ){
            System.out.println("O maior número é: " + b);
            if ( a > c ){
                System.out.println("O segundo maior número é: " + a);
                System.out.println("O menor número é: " + c);
            }
            else {
                System.out.println("O segundo maior número é: " + c);
                System.out.println("O menor número é: " + a);
            }
        }
        else if ( c > a && c > b ){
            System.out.println("O maior número é: " + c);
            if ( b > a ) {
                System.out.println("O segundo maior número é: " + b);
                System.out.println("O menor número é: " + a);
            }
            else {
                System.out.println("O segundo maior número é: " + a);
                System.out.println("O menor número é: " + c);
            }
        }
    }
}