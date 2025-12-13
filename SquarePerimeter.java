import java.util.Scanner;

public class SquarePerimeter {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        // Input side of the square
        
        double side = Scanner.nextDouble();

        // Calculate perimeter
        double perimeter = 4 * side;

        // Display result
        System.out.println("Perimeter of the square = " + perimeter);

         }
}
