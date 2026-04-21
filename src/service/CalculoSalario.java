package service;

public class CalculoSalario {

    public void calcular (double salario) {
        if (salario <= 34712) {
            System.out.println("Será cobrado uma taxa de 9.70% do seu salário de R$" + salario + ", sendo apenas R$" + (9.70*salario)/100);
            System.out.println("Valor após remoção da taxa: R$" + (salario - (9.70*salario)/100));
        } else if (salario >= 34713 && salario <= 68507) {
            System.out.println("Será cobrado uma taxa de 37.35% do seu salário de R$" + salario + ", sendo apenas R$" + (37.35*salario)/100);
            System.out.println("Valor após remoção da taxa: R$" + (salario - (37.35*salario)/100));
        } else {
            System.out.println("Será cobrado uma taxa de 49.50% do seu salário de R$" + salario + ", sendo apenas R$" + (49.50*salario)/100);
            System.out.println("Valor após remoção da taxa: R$" + (salario - (49.50*salario)/100));
        }
    }
}
