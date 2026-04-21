import java.util.Scanner;
import service.CalculoSalario;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o seu salario: ");
        double salario = sc.nextDouble();

        CalculoSalario calculadora = new CalculoSalario();

        calculadora.calcular(salario);

        sc.close();
    }
}