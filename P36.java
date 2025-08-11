import java.util.*;

public class P36 {
    public static void factorial(int n){
        if(n<0){
            System.out.println("Invalid Number");
            return;
        }
        int factorial = 1;
        for(int i=n;i>0;i--){
            factorial=factorial*i;
        }
        System.out.println("The factorial of "+n+" is "+factorial);
        return;
    }
    public static void main(String args[]){
        System.out.print("Enter the number whose factorial is required : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        factorial(n);
        sc.close();
    }
}