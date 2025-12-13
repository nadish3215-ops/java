import java.util.Scanner;

public class bytes{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        
        double bytes=sc.nextInt();
        
        
        
        double bits=bytes*8;

        // Output
        System.out.println(bits);
        
        
    }
}