import java.util.*;

public class P136 {
    public static void main(String args[]) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("\nThe required pattren is :\n");

        for(int i=0; i<n; i++) {
            for(int j=n-i-1; j>0; j--) {
                System.out.print(" ");
            }
            for(int j=0; j<=i; j++) {
                System.out.print(i+1 + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}