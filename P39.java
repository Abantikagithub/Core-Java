import java.util.*;

public class P39 {
    public static int printGreater(int a,int b){
        if(a>b){
            return a;
        }
        else if(a<b){
            return b;
        }
        return 0;
    }
    public static void main(String args[]){
        System.out.print("Enter 1st number : ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int b=sc.nextInt();
        System.out.println(printGreater(a,b)+" is greater");
        sc.close();
    }
}