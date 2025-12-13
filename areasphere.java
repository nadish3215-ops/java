import java.util.Scanner;

public class areasphere{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radius =sc.nextInt();
        
        double surfaceArea = 4 * Math.PI*radius*radius;
        double volume = (4.0/3.0)*Math.PI*radius*radius*radius;
        System.out.println(surfaceArea);
        System.out.println(volume);

    }
}