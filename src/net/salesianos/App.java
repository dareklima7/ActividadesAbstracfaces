package net.salesianos;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // RECTÁNGULO
        System.out.println("RECTÁNGULO");
        System.out.print("Introduce la base: ");
        double base = sc.nextDouble();
        System.out.print("Introduce la altura: ");
        double altura = sc.nextDouble();

        Rectangulo r = new Rectangulo(base, altura);

        System.out.println("\nRectángulo creado:");
        System.out.println("Base: " + base + " | Altura: " + altura);
        System.out.println("Área: " + r.calcularArea());
        System.out.println("Perímetro: " + r.calcularPerimetro());

        // CÍRCULO
        System.out.println("\nCÍRCULO");
        System.out.print("Introduce el radio: ");
        double radio = sc.nextDouble();

        Circulo c = new Circulo(radio);

        System.out.println("\nCírculo creado:");
        System.out.println("Radio: " + radio);
        System.out.println("Área: " + c.calcularArea());
        System.out.println("Perímetro: " + c.calcularPerimetro());

        sc.close();
    }
}
