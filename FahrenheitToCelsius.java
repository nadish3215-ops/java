import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input temperature in Fahrenheit
        
        double fahrenheit = scanner.nextDouble();

        // Convert to Celsius
        double celsius = (5.0 / 9) * (fahrenheit - 32);

        // Display result
        System.out.println( celsius + "°C");

        scanner.close();
    }
}

    


        