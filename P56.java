import java.util.*;

public class P56 {
    public static void main(String args[]){
        System.out.print("Enter a string : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        StringBuilder sb=new StringBuilder(string);
        int l=sb.length();
        for(int i=0;i<l/2;i++){
            char t1=sb.charAt(i);
            char t2=sb.charAt(l-i-1);
            sb.setCharAt(i,t2);
            sb.setCharAt(l-i-1,t1);
        }
        System.out.println("The reversed String is : "+sb);
        sc.close();
    }
}