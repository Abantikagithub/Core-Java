import java.util.*;

public class P38 {
    public static int sumOdd(int n){
        int sum=0;
        for(int i=1;i<=n;i=i+2){
            sum=sum+i;
        }
        return sum;
    }
    public static void main(String args[]){
        System.out.print("Enter value of n : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Sum of all odd numbers from 1 to "+n+" is "+sumOdd(n));
        sc.close();
    }
}