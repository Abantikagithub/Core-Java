import java.util.*;

public class P88 {
    public static String moveChar(String string,char character,int index){
        if(index==string.length()){
            String newString="";
            return newString;
        }
        String newString=moveChar(string,character,index+1);
        if(string.charAt(index)==character){
            newString=newString+character;
        }else{
            newString=string.charAt(index)+newString;
        }
        return newString;
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.print("Enter the character you want to move to the end of string : ");
        char character=sc.next().charAt(0);
        System.out.println("The required String is : "+moveChar(string,character,0));
        sc.close();
    }
}