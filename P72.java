import java.util.*;

public class P72 {
    public static int calculateFib(int n){
        if(n==1){
            return 0;
        }else if(n==2){
            return 1;
        }
        int fib=calculateFib(n-1)+calculateFib(n-2);
        return fib;
    }
    public static void main(String args[]){
        System.out.print("Enter number of terms of fibonacci sequence you want to print : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("\nThe fibonacci sequence is");
        for(int i=1;i<=n;i++){
            System.out.print(calculateFib(i)+"\t");
        }
        sc.close();
    }
}