import java.util.*;

public class P130 {
    public static void main(String args[]) {
        System.out.print("Enter number of rows to be printed : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = 1;
        System.out.println("\nThe required pattren is :\n");
        
        for(int i=0; i<n; i++) {
            for(int j=0; j<=i; j++) {
                System.out.print(x + "\t");
                x++;
            }
            System.out.println();
        }
        sc.close();
    }
}