import java.util.Scanner;
public class CalculadoraBhaskara {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor de a: ");
        double a = scanner.nextDouble();

        System.out.print("Digite o valor de b: ");
        double b = scanner.nextDouble();

        System.out.print("Digite o valor de c: ");
        double c = scanner.nextDouble();

        double delta = (b * b) - (4 * a * c);

        if (a == 0) {
            System.out.println("O valor de a não pode ser zero em uma equação do 2º grau");
        } else if (delta < 0) {
            System.out.println("A equação não possui raízes reais porque o Delta é negativo: " + delta);
        } else {
            double resultado_x1 = (-b + Math.sqrt(delta)) / (2 * a);
            System.out.println("O valor de X1 é: " + resultado_x1);

            double resultado_x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("O valor de X2 é: " + resultado_x2);
        }
    }
}