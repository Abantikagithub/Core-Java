import java.util.*;

public class P34 {

    public static int sum(int a,int b){
        return a+b;
    }
    public static void main(String args[]){
        System.out.print("Enter 1st number : ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int b=sc.nextInt();

        System.out.println("The sum of two numbers is "+sum(a,b));
        sc.close();
    }
}
