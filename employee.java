import java.util.Scanner;

public class employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        
        double basic = sc.nextDouble();

        
        double daPercent = sc.nextDouble();

        
        double hraPercent = sc.nextDouble();

        // Calculation
        double da = basic * daPercent / 100;
        double hra = basic * hraPercent / 100;
        double grossSalary = basic + da + hra;

        // Output
        System.out.println( da);
        System.out.println( hra);
        System.out.println( grossSalary);

        
    }
}

