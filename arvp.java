import java.util.Scanner;

public class arvp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int radius = sc.nextInt();

        double surfacearea = 6* radius*radius;
        double volume=radius*radius*radius;
        double perimeter=4*radius;

        System.out.println( surfacearea);
        System.out.println(volume);
        System.err.println(perimeter);
        
        
    }
}
