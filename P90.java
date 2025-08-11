import java.util.*;

public class P90 {
    public static void removeDuplicates(String string,int index){
        if(index>=string.length()){
            System.out.println("The required String is : "+string);
            return;
        }
        String newString=string.substring(0,index+1);
        string=newString+removeCharacter(string,index,string.charAt(index));
        removeDuplicates(string,index+1);
    }
    public static String removeCharacter(String string,int index,char character){
        if(index==string.length()){
            return "";
        }
        String newString=removeCharacter(string,index+1,character);
        if(string.charAt(index)==character){}
        else{
            newString=string.charAt(index)+newString;
        }
        return newString;
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        removeDuplicates(string,0);
        sc.close();
    }
}