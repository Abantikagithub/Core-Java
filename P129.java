import java.util.*;

public class P129 {
    public static void main(String args[]) {
        System.out.print("Enter number of rows to be printed : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("\nThe required pattern is :\n");

        for(int i=n; i>0; i--) {
            for(int j=1; j<=i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}