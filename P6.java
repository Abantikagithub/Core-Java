import java.util.*;

public class P6 {
    public static void main(String args[]){
        System.out.print("Enter 1 to print Hello\nEnter 2 to print Namaste\nEnter 3 to print Bonjour\nEnter here : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n==1){
            System.out.println("Hello! How are you ?");
        }
        else if(n==2){
            System.out.println("Namaste! Kaise hai aap ?");
        }
        else if(n==3){
            System.out.println("Bonjour");
        }
        else{
            System.out.println("Invalid Input");
        }
        sc.close();
    }
}
