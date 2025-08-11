import java.util.*;

public class P35 {
    public static int product(int a,int b){
        return a*b;
    }
    public static void main(String args[]){
        System.out.print("Enter 1st number : ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int b=sc.nextInt();
        System.out.println("The product of two numbers is "+product(a,b));
        sc.close();
    }
}
