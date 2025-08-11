import java.util.*;

public class P79 {
    public static void printReverseString(String string,int index){
        System.out.print(string.charAt(index));
        if(index==0){
            return;
        }
        printReverseString(string,index-1);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.print("The reverse of String "+string+" is : ");
        printReverseString(string,string.length()-1);
        sc.close();
    }
}