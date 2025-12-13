import java.util.Scanner;

public class CelsiusoFahrenheit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input temperature in Celsius
        
        int celsius = scanner.nextInt();

        // Convert to Fahrenheit
        double fahrenheit = (9.0 / 5) * celsius + 32;

        // Display result
        System.out.println(celsius + "°C = " + fahrenheit + "°F");
        
        

        scanner.close();
    }
}
