package application;

import entities.entities_employee;

import java.util.Locale;
import java.util.Scanner;

public class program_employee {
    static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        entities_employee rect = new entities_employee();
        System.out.println("Digite o nome do Empregado:");
        rect.name = sc.nextLine();
        System.out.println("Digite o nome do Salário Bruto:");
        rect.grossSalary = sc.nextDouble();
        System.out.println("Digite o nome da Taxa:");
        rect.Tax = sc.nextDouble();
        System.out.println("Name:" + rect.name);
        System.out.printf("Gross Salary: %.2f%n", rect.grossSalary);
        System.out.printf("Tax:%.2f%n", rect.red());


        sc.close();


    }
}
