import java.util.*;

public class P53 {
    public static void main(String args[]){
        System.out.print("Enter the String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        StringBuilder sb=new StringBuilder(string);
        System.out.println("The Given String is : "+sb);
        System.out.print("Enter the index of character you want to replace : ");
        int indexCharacter=sc.nextInt();
        System.out.print("Enter the character with which you want to replace : ");
        char newCharacter=sc.next().charAt(0);
        sb.setCharAt(indexCharacter-1,newCharacter);
        System.out.println("The new String is : "+sb);
        sc.close();
    }
}