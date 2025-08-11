import java.util.*;

public class P33 {
    public static void printName(String name){
        System.out.print(name);
        return;
    }
    public static void main(String args[]){
        System.out.print("Enter a name : ");
        Scanner sc=new Scanner(System.in);
        String name=sc.next();
        
        printName(name);
        sc.close();
    }
}
