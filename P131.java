import java.util.*;

public class P131 {
    public static void main(String args[]) {
        System.out.print("Enter number of rows to be printed : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("\nThe required pattern is :\n");

        for(int i=1; i<=n; i++) {
            int x = i % 2;
            for(int j=0; j<i; j++) {
                System.out.print(x + " ");
                x = (x == 1) ? 0 : 1;
            }
            System.out.println();
        }
        sc.close();
    }
}