import java.io.*;
import java.util.*;
public class EvenOddFile {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("input.txt"));
            BufferedWriter even = new BufferedWriter(new FileWriter("even.txt"));
            BufferedWriter odd = new BufferedWriter(new FileWriter("odd.txt"));

            while (sc.hasNextInt()) {
                int n = sc.nextInt();
                if (n % 2 == 0)
                    even.write(n + " ");
                else
                    odd.write(n + " ");
            }
            sc.close();
            even.close();
            odd.close();

            System.out.println("Done!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
