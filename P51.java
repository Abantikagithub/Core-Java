import java.util.*;

public class P51 {
    public static void main(String args[]){
        System.out.print("Enter String 1 : ");
        Scanner sc=new Scanner(System.in);
        String s1=sc.next();
        System.out.print("Enter String 2 : ");
        String s2=sc.next();
        if(s1.compareTo(s2)==0){
            System.out.println("String 1 is equal to String 2");
        }
        else if(s1.compareTo(s2)>0){
            System.out.println("String 1 is greater than String 2");
        }
        else if(s1.compareTo(s2)<0){
            System.out.println("String 1 is smaller than String 2");
        }
        sc.close();
    }
}
