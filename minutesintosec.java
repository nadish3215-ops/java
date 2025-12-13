import java.util.Scanner;

public class minutesintosec{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        
        double min=sc.nextInt();
        
        // Calculations
        double sec=min*60;

        // Output
        System.out.println(sec);
        
        
    }
}
