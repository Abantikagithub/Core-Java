import java.util.*;

public class P134 {
    public static void main(String args[]) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("\nThe required pattren is :\n");

        for(int i=0; i<n; i++) {
            for(int j=n-i-1; j>0; j--) {
                System.out.print("  ");
            }
            for(int j=0; j<n; j++) {
                if(i ==0 || j == 0 || i == n-1 || j == n-1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}