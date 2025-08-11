import java.util.*;

public class P86 {
    public static void moveChar(String string,char character,int index,String helper,String newString){
        if(index==string.length()){
            newString=newString+helper;
            System.out.println("The required String is : "+newString);
            return;
        }
        if(string.charAt(index)==character){
            helper=helper+character;
        }else{
            newString=newString+string.charAt(index);
        }
        moveChar(string,character,index+1,helper,newString);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.print("Enter the character you want to move to the end of string : ");
        char character=sc.next().charAt(0);
        moveChar(string,character,0,"","");
        sc.close();
    }
}