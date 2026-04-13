import java.io.*;
public class FileReadWriteExample {
    public static void main(String[] args) {
        String filename = "example.txt"; // File to write and read
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Hello, this is a sample text.");
            writer.newLine(); // new line
            writer.write("This is the second line of the file.");
            System.out.println("Data written to " + filename);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
        System.out.println("\nContents of the file:");
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line); // Display each line on console
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}
