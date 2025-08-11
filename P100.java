import java.util.*;

public class P100 {
    public static void permutations(String string,String newString){
        if(string.length()==0){
            System.out.println(newString);
            return;
        }
        for(int i=0;i<string.length();i++){
            char currentCharacter=string.charAt(i);
            String str=string.substring(0,i)+string.substring(i+1);
            permutations(str,newString+currentCharacter);
        }
    }
    public static void main(String args[]){
        System.out.print("Enter a string : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.println("All possible combinations of String "+string+" are : ");
        permutations(string,"");
        sc.close();
    }
}