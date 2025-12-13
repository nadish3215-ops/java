import java.util.Scanner;

public class sim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        
        int princple = sc.nextInt();
        int rateofinterest=sc.nextInt();
        int time=sc.nextInt();
        int SI=(princple*rateofinterest*time/100);


        // Calculation
        
        // Output
        System.out.println( SI);
        
        
    }
}
