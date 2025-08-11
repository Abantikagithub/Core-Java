import java.util.*;

public class P37 {
    public static double average(int a,int b,int c){
        double average=(a+b+c)/3.0;
        return average;
    }
    public static void main(String args[]){
        System.out.print("Enter 1st number : ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int b=sc.nextInt();
        System.out.print("Enter 3rd number : ");
        int c=sc.nextInt();
        System.out.println("The average of three numbers is "+average(a,b,c));
        sc.close();
    }
}