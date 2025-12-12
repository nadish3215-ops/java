import java.util.Scanner;

public class lastdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int N = sc.nextInt();

        int lastDigit = N % 10;  // modulus gives last digit

        System.out.println( lastDigit);
    }
}
