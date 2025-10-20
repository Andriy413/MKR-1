import java.util.Scanner;

interface Shape {
    double getArea();
}

class Square implements Shape {
    double a;

    Square(double side) {
        a = side;
    }

    public double getArea() {
        return a * a;
    }
}

class Circle implements Shape {
    double r;

    Circle(double radius) {
        r = radius;
    }

    public double getArea() {
        return 3.14 * r * r;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть довжину сторони квадрата: ");
        double side = scanner.nextDouble();

        System.out.print("Введіть радіус кола: ");
        double radius = scanner.nextDouble();

        Shape square = new Square(side);
        Shape circle = new Circle(radius);

        System.out.println("Площа квадрата: " + square.getArea());
        System.out.println("Площа кола: " + circle.getArea());

        scanner.close();
    }
}
