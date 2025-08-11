import java.util.*;
public class P143 {
    public static int sumOfDigits(int n) {
        int sum = 0;
        for(int i=n; i>0; i/=10) {
            sum = sum + i % 10;
        }
        return sum;
    }
    public static void main(String args[]) {
        System.out.print("Enter a natural number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("\nSum of the digits of " + n + " is " + sumOfDigits(n));
        sc.close();
    }
}