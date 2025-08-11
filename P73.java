import java.util.*;

public class P73 {
    public static void printFib(int a,int b,int n){
        if(n==0){
            return;
        }
        int sum=a+b;
        System.out.print(sum+"\t");
        printFib(b,sum,n-1);
    }
    public static void main(String args[]){
        System.out.print("Enter no. of terms of fibonacci sequence you want to print (n>1) : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print("\nThe Fibonacci sequence is\n0\t1\t");
        printFib(0,1,n-2);
        sc.close();
    }
}