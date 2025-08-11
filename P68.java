import java.util.*;

public class P68 {
    public static int sumNumber(int n){
        if(n==0){
            return 0;
        }
        int sum=n+sumNumber(n-1);
        return sum;
    }
    public static void main(String args[]){
        System.out.print("Enter a natural number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("The sum of first "+n+" natural numbers is "+sumNumber(n));
        sc.close();
    }
}
