import java.util.*;

public class P126 {
    public static void main (String args[]) {
        System.out.print("Enter number of rows to be printed : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char c = 'A';

        for(int i=0; i<n; i++) {
            for(int j=0; j<=i; j++) {
                System.out.print(c + " ");
                c++;
            }
            System.out.println();
        }
        sc.close();
    }
}