import java.util.*;

public class P66 {
    public static void printNumber(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        n--;
        printNumber(n);
    }
    public static void main(String args[]){
        System.out.print("Enter a natural number (n>1) : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Required numbers are");
        printNumber(n);
        sc.close();
    }
}
