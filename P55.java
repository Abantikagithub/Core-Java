import java.util.*;

public class P55 {
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        StringBuilder sb=new StringBuilder(string);
        System.out.print("Enter the string to be appended in the given string : ");
        String added=sc.next();
        sb.append(added);
        System.out.print("Tne new String is : "+sb);
        sc.close();
    }
}
