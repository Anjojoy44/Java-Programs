package graphics;
import java.util.*;

public class square implements Shape {
    int s, a, p;
    Scanner sc = new Scanner(System.in);

    public void getter() {
        System.out.println("Enter the side of square:");
        s = sc.nextInt();
    }

    public void area() {
        a = s * s;
        System.out.println(a);
    }

    public void perimeter() {
        p = 4 * s;
        System.out.println(p);
    }
}
