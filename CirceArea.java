import java.util.Scanner;

public class CirceArea {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input radius
        
        double radius = scanner.nextDouble();

        // Calculate area
        double area = Math.PI * radius * radius;

        // Display result
        System.out.println( area);

        scanner.close();
    }
}
