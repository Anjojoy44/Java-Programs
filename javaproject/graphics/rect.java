package graphics;
import java.util.*;

public class rect implements Shape {
    int l, b, a, p;
    Scanner sc = new Scanner(System.in);

    public void getter() {
        System.out.println("Enter the length of rectangle:");
        l = sc.nextInt();

        System.out.println("Enter the breadth of rectangle:");
        b = sc.nextInt();
    }

    public void area() {
        a = l * b;
        System.out.println(a);
    }

    public void perimeter() {
        p = 2 * (l + b);
        System.out.println(p);
    }
}
