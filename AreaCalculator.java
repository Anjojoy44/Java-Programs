import java.util.Scanner;
class AreaCalculator {
    double area(double length, double breadth) {
        return length * breadth;
    }
    double area(double radius) {
        return 3.14159 * radius * radius;
    }
    int area(int side) {
        return side * side;
    }
    double area(double base, double height, int triangle) {
        return 0.5 * base * height;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AreaCalculator obj = new AreaCalculator();
        int choice;
        do {
            System.out.println("\n===== AREA CALCULATOR =====");
            System.out.println("1. Rectangle");
            System.out.println("2. Circle");
            System.out.println("3. Square");
            System.out.println("4. Triangle");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter length: ");
                    double length = sc.nextDouble();
                    System.out.print("Enter breadth: ");
                    double breadth = sc.nextDouble();
                    System.out.println("Area of Rectangle: " + obj.area(length, breadth));
                    break;
                case 2:
                    System.out.print("Enter radius: ");
                    double radius = sc.nextDouble();
                    System.out.println("Area of Circle: " + obj.area(radius));
                    break;
                case 3:
                    System.out.print("Enter side: ");
                    int side = sc.nextInt();
                    System.out.println("Area of Square: " + obj.area(side));
                    break;
                case 4:
                    System.out.print("Enter base: ");
                    double base = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double height = sc.nextDouble();
                    System.out.println("Area of Triangle: " + obj.area(base, height, 1));
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
        sc.close();
    }
}

