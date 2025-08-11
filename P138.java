import java.util.*;
public class P138 {
    public static long factorial(int n) {
        long f = 1;
        for(int i=2; i<=n; i++){
            f = f * i;
        }
        return f;
    }
    public static long C(int n, int r) {
        return factorial(n) / (factorial(n - r) * factorial(r));
    }
    public static void main(String args[]) {
        System.out.print("To calculate binomial coefficient(C(n,r))\nEnter value of n : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print("Enter value of r : ");
        int r = sc.nextInt();
        System.out.println("\nValue of C(n,r) = " + C(n,r));
        sc.close();
    }
}