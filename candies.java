import java.util.Scanner;

public class candies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        
        int candies = sc.nextInt();
        int people=sc.nextInt();
        int eachShare=candies/people;
        int remaining=candies%people;


        // Calculation
        
        // Output
        System.out.println( eachShare);
        System.out.println(remaining);

        
    }
}
