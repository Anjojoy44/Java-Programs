import graphics.*;
public class TestGraphics {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(5, 3);
        Triangle t = new Triangle(4, 6);
        Square s = new Square(4);
        Circle c = new Circle(2.5);
        System.out.println("Area of Rectangle: " + r.area());
        System.out.println("Area of Triangle: " + t.area());
        System.out.println("Area of Square: " + s.area());
        System.out.println("Area of Circle: " + c.area());
    }
}
