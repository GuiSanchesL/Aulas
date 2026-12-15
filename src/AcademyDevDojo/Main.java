package AcademyDevDojo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        double c = scan.nextDouble();
        int d = scan.nextInt();
        int e = scan.nextInt();
        double f = scan.nextDouble();
        double valorApagar=(b*c)+(e*f);
        System.out.printf("VALOR A PAGAR: R$ %  .2f%n " + valorApagar);
    }
}
