import java.util.*;

public class P132 {
    public static void main(String args[]) {
        System.out.print("Enter number of rows of pattern (Enter an even number) : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n % 2 == 0) {
            n /= 2;
            System.out.println("\n The required pattern is :\n");

            for(int i=0; i<n; i++) {
                for (int j=0; j<=i; j++){
                    System.out.print("* ");
                }
                for(int j=2*(n-i-1); j>0; j--) {
                    System.out.print("  ");
                }
                for(int j=0; j<=i; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
            for(int i=n; i>0; i--) {
                for (int j=0; j<i; j++){
                    System.out.print("* ");
                }
                for(int j=2*(n-i); j>0; j--) {
                    System.out.print("  ");
                }
                for(int j=0; j<i; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
        } else {
            System.out.println("\nInvalid input ! Please run the program again and enter an even number");
        }
        sc.close();
    }
}