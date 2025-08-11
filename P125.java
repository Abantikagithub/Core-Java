import java.util.*;

public class P125 {
    public static void main (String args[]) {
        System.out.print("Enter a natural number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print("The reverse of " + n + " is ");

        for(int i = n; i > 0; i /= 10){
            System.out.print(i % 10);
        }
        sc.close();
    }
}