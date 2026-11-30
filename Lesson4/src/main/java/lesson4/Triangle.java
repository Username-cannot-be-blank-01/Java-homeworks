package lesson4;

import static java.lang.Math.*;

public class Triangle {
    private final double[] a;
    private final double[] b;
    private final double[] c;

    public Triangle(double[] a, double[] b, double[] c) {
        this.a = a;
        this.b = b;
        this.c = c;

        if (a == null || b == null || c == null || a.length != 2 || b.length != 2 || c.length != 2) {
            throw new IllegalArgumentException("Каждая точка должна содержать 2 координаты (x, y).");
        }

        double doubleArea = (b[0] - a[0]) * (c[1] - a[1]) - (b[1] - a[1]) * (c[0] - a[0]);

        if (Math.abs(doubleArea) < 1e-9) {
            throw new IllegalArgumentException("Вырожденный треугольник.");
        }
    }

    public static void main(String[] args) {

        Triangle triangle1 = new Triangle(
                new double[]{2.0, 0},
                new double[]{8.0, 0},
                new double[]{5.0, 4.0}
        );
        Triangle triangle2 = new Triangle(
                new double[]{2.0, 1.5},
                new double[]{2.0, 2.0},
                new double[]{3.3, 3.3}
        );
        Triangle triangle3 = new Triangle(
                new double[]{2.2, 8.3},
                new double[]{8.6, 12.7},
                new double[]{5.3, 4.3}
        );

        triangle1.printInfo();
        triangle2.printInfo();
        triangle3.printInfo();
    }

    public void printInfo() {
        double side1 = sideLength(a, b);
        double side2 = sideLength(b, c);
        double side3 = sideLength(a, c);

        System.out.printf("Сторона 1: %.2f%n", side1);
        System.out.printf("Сторона 2: %.2f%n", side2);
        System.out.printf("Сторона 3: %.2f%n", side3);
        System.out.printf("Периметр треугольника: %.2f%n", calcPerimeter(side1, side2, side3));
        System.out.printf("Площадь треугольника: %.2f%n%n", calcArea(side1, side2, side3));
    }

    private double sideLength(double[] point1, double[] point2) {
        return sqrt(pow(point1[0] - point2[0], 2) + pow(point1[1] - point2[1], 2));
    }

    public double calcPerimeter(double side1, double side2, double side3) {
        return side1 + side2 + side3;
    }

    public double calcArea(double side1, double side2, double side3) {
        double p = calcSemiperimeter(side1, side2, side3);

        return sqrt(p * (p - side1) * (p - side2) * (p - side3));

    }

    private double calcSemiperimeter(double side1, double side2, double side3) {
        return (side1 + side2 + side3) / 2.0;
    }

}
