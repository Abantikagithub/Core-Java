import java.util.*;
public class P140 {
    public static long decimalToBinary(int n) {
        long s = 0;
        for(int i=n, j=0; i>0; i/=2, j++) {
            s = s + (i % 2) * (int) Math.pow(10, j);
        }
        return s;
    }
    public static void main(String args[]) {
        System.out.print("Enter a decimal number which need to be converted to binary : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("\nThe value of " + n + " is " + decimalToBinary(n) + " in binary\n");
        sc.close();
    }
}