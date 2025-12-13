import java.util.Scanner;

public class dis{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        
        double speed=sc.nextInt();
        
        
        double time=sc.nextInt();

        double distance=speed*time;

        // Output
        System.out.println(distance);;
        
        
    }
}