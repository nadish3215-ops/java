import java.util.Scanner;

public class DifferenceTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int diff = a - b;

        System.out.println("Difference: " + diff);
    }
}
