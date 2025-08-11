import java.util.*;

public class P124 {
    public static void main (String args[]) {
        System.out.print("Enter a natural number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int new_number = 0;

        for(int i = n; i > 0; i /= 10){
            int k = i % 10;
            new_number *= 10;
            new_number += k;
        }

        System.out.println("The reverse of " + n + " is " + new_number);
        sc.close();
    }
}
