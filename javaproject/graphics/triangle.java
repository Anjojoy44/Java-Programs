package graphics;
import java.util.*;

public class triangle implements Shape {
    double a, b, c, h, area, p;
    Scanner sc = new Scanner(System.in);

    public void getter() {
        System.out.println("Enter base of triangle:");
        b = sc.nextDouble();

        System.out.println("Enter height of triangle:");
        h = sc.nextDouble();

        System.out.println("Enter first side:");
        a = sc.nextDouble();

        System.out.println("Enter second side:");
        c = sc.nextDouble();
    }

    public void area() {
        area = 0.5 * b * h;
        System.out.println(area);
    }

    public void perimeter() {
        p = a + b + c;
        System.out.println(p);
    }
}
