import java.util.Scanner;

public class middle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a =sc.nextInt();
        int middledigit=((a/10)%10);
        System.out.println(middledigit);

    }
}
