package application;
import java.awt.geom.Area;
import java.util.Locale;
import java.util.Scanner;
import entities.products;
public class program {
    public static void  main (String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        products rect = new products();

        System.out.println("Enter reactangle wigh and weight:");
        rect.widht = sc.nextDouble();
        rect.height = sc.nextDouble();

        System.out.printf("Area = %.2f%n", rect.area());
        System.out.printf("Perimeter = %.2f%n", rect.perimeter());
        System.out.printf("Diagonal = %.2f%n", rect.diagonal());
        sc.close();


    }

}
