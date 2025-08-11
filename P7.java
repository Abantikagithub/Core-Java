import java.util.*;

public class P7 {
    public static void main(String args[]){
        System.out.print("Enter 1 to print Hello\nEnter 2 to print Namaste\nEnter 3 to print Bonjour\nEnter here : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        switch(n){
            case 1 : System.out.println("Hello");
            break;
            case 2 : System.out.println("Namaste");
            break;
            case 3 : System.out.println("Bonjour");
            break;
            default : System.out.println("Invalid Input");
        }
        sc.close();
    }
}
