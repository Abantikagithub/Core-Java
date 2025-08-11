import java.util.*;

public class P49 {
    public static void main(String args[]){
        System.out.print("Enter your first name : ");
        Scanner sc=new Scanner(System.in);
        String firstName=sc.next();
        System.out.print("Enter your full name : ");
        String fullName=sc.nextLine();
        System.out.println("\nYour first name is "+firstName);
        System.out.println("Your full name is "+fullName);
        sc.close();
    }
}
