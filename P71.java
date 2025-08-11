import java.util.*;

public class P71 {
    public static void factorial(int n,int fact){
        if(n==0){
            System.out.println("The factorial is "+fact);
            return;
        }
        fact=fact*n;
        factorial(n-1,fact);
    }
    public static void main(String args[]){
        System.out.print("Enter a whole number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        factorial(n,1);
        sc.close();
    }
}
