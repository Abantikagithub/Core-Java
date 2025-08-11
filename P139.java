import java.util.*;
public class P139 {
    public static int binaryToDecimal(int n) {
        int s = 0;
        for(int i=n, j=0; i>0; i/=10, j++) {
            int digit = i % 2;
            s += digit * (int)Math.pow(2, j);
        }
        return s;
    }
    public static void main(String args[]) {
        System.out.print("Enter a binary number which needs to be converted to decimal : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("\nThe value of " + n + " is " + binaryToDecimal(n) + " in decimal\n");
        sc.close();
    }
}