import java.util.Scanner;

public class SplitBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter total bill amount: ");
        double totalBill = sc.nextDouble();

        // Calculation
        double eachShare = totalBill / 3;

        // Output
        System.out.println("Each friend should pay = " + eachShare);

        
    }
}
