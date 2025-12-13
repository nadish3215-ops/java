import java.util.Scanner;

public class areacu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double l =sc.nextInt();
        double h=sc.nextInt();
        double b=sc.nextInt();
        double surfaceArea = 2 * (l*b + b*h + h*l);
        double volume = l * b * h;
        System.out.println(surfaceArea);
        System.out.println(volume);

    }
}