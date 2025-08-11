import java.util.*;
public class P141 {
    public static void checkPalindrome(int n) {
        int new_n = 0;
        for(int i=n; i>0; i/=10) {
            new_n = new_n * 10 + i % 10;
        }
        if(n == new_n) {
            System.out.println(n + " is a Palindrome number");
        } else {
        System.out.println(n + " is not a Palindrome number");
        }
    }
    public static void main(String args[]) {
        System.out.print("Enter a natural number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        checkPalindrome(n);
        sc.close();
    }
}