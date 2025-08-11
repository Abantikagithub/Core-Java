import java.util.*;

public class P54 {
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        StringBuilder sb=new StringBuilder(string);
        System.out.print("Enter the character to be inserted : ");
        char insertedCharacter=sc.next().charAt(0);
        System.out.print("Enter the index at which character is to be inserted : ");
        int indexCharacter=sc.nextInt();
        sb.insert(indexCharacter-1,insertedCharacter);
        System.out.println("The new String is : "+sb);
        System.out.print("For deleting a substring from the given string\nEnter its starting index : ");
        int startIndex=sc.nextInt();
        System.out.print("Enter the ending index : ");
        int endIndex=sc.nextInt();
        sb.delete(startIndex-1,endIndex);
        System.out.println("The new String is : "+sb);
        sc.close();
    }
}
