import java.util.*;

public class P5 {
    public static void main(String args[]){
        System.out.print("Enter 1st number : ");
        Scanner sc =new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int b=sc.nextInt();
        if(a==b){
            System.out.print(a);
            System.out.print(" is equal to ");
            System.out.print(b);
        }
        else if(a>b){
            System.out.print(a);
            System.out.print(" is greater than ");
            System.out.print(b);
        }
        else if(a<b){
            System.out.print(a);
            System.out.print(" is lesser than ");
            System.out.print(b);
        }
        else{
            System.out.println("Invalid input");
        }
        sc.close();
    }
}
