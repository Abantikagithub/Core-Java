import java.util.*;

public class P78 {
    public static StringBuilder reverseString(StringBuilder string,int i){
        if(i==0){
            return string;
        }
        string=reverseString(string,i-1);
        char temp=string.charAt(string.length()-i);
        string.setCharAt(string.length()-i,string.charAt(i-1));
        string.setCharAt(i-1,temp);
        return string;
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        StringBuilder sb=new StringBuilder(string);
        System.out.println("The reverse of String "+string+" is : "+reverseString(sb,string.length()/2));
        sc.close();
    }
}