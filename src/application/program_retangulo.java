package application;

import entities.entities_retangulo;

import java.util.Locale;
import java.util.Scanner;

public class program_retangulo {
    static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        entities_retangulo rect = new entities_retangulo();

        System.out.println("Enter reactangle wigh and weight:");
        rect.widht = sc.nextDouble();
        rect.height = sc.nextDouble();

        System.out.printf("Area = %.2f%n", rect.area());
        System.out.printf("Perimeter = %.2f%n", rect.perimeter());
        System.out.printf("Diagonal = %.2f%n", rect.diagonal());
        sc.close();


    }

}
