import java.util.*;

public class P87 {
    public static String moveChar(String string,char character,int index,int helper){
        if(index==string.length()){
            String newString="";
            for(int i=0;i<helper;i++){
                newString=newString+character;
            }
            return newString;
        }
        if(string.charAt(index)==character){
            helper++;
        }
        String newString=moveChar(string,character,index+1,helper);
        if(string.charAt(index)!=character){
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
        System.out.println("The required String is : "+moveChar(string,character,0,0));
        sc.close();
    }
}