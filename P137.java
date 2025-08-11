import java.util.*;

public class P137 {
    public static void main(String args[]) {
        System.out.print("Enter number of rows to be printed : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("\nThe required pattern is\n");

        for(int i=0; i<n; i++) {
            for(int j=n-i-1; j>0; j--) {
                System.out.print("  ");
            }
            for(int j=i; j>=0; j--) {
                System.out.print(j+1 + " ");
            }
            for(int j=1; j<=i; j++) {
                System.out.print(j+1 + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}