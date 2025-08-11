import java.util.*;

public class P74 {
    public static int power(int x,int n){
        if(n==0){
            return 1;
        }
        int pow=x*power(x,n-1);
        return pow;
    }
    public static void main(String args[]){
        System.out.print("Enter an integer : ");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        System.out.print("Enter value of index/power : ");
        int n=sc.nextInt();
        System.out.println(x+"^"+n+" = "+power(x,n));
        sc.close();
    }
}