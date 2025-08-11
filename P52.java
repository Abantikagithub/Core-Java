import java.util.*;

public class P52 {
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.print("For getting a substring\nEnter position of 1st character you want to print : ");
        int firstCharacter=sc.nextInt();
        System.out.print("Enter positon of last character you want to print : ");
        int lastCharacter=sc.nextInt();
        String subString=string.substring(firstCharacter-1,lastCharacter);
        System.out.println("The required substring is : "+subString);
        sc.close();
    }
}
