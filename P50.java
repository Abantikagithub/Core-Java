import java.util.*;

public class P50 {
    public static void main(String args[]){
        System.out.print("Enter your first name : ");
        Scanner sc=new Scanner(System.in);
        String firstName=sc.next();
        System.out.print("Enter your last name : ");
        String lastName=sc.next();
        String fullName=firstName+" "+lastName;
        System.out.println("Your full name is "+fullName);
        System.out.println("The length of full name string is "+fullName.length());
        for(int i=0;i<fullName.length();i++){
            System.out.print(fullName.charAt(i)+" ");
        }
        sc.close();
    }
}