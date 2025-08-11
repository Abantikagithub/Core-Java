import java.util.*;

public class P70 {
    public static int factorial(int n){
        if(n==0){
            return 1;
        }
        int fact=n*factorial(n-1);
        return fact;
    }
    public static void main(String args[]){
        System.out.print("Enetra whole number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("The factorial of "+n+" is "+factorial(n));
        sc.close();
    }
}