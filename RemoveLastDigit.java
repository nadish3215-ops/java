import java.util.Scanner;

public class RemoveLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int N = sc.nextInt();

        int result = N / 10;   // removes last digit

        System.out.println( result);
    }
}
