import java.util.*;

public class P81 {
    public static void extremeOccurance(String string,int index,int first,int last,char character){
        int realIndex=string.length()-index-1;
        if(string.charAt(realIndex)==character){
            if(first<0){
                first=last=realIndex;
                System.out.println("Character "+character+" first occurs at index : "+first);
            }else{
                last=realIndex;
            }
        }
        if(index==0){
            System.out.println("Character "+character+" last occurs at index : "+last);
            return;
        }
        extremeOccurance(string,index-1,first,last,character);
    }
    public static void main(String args[]){
        System.out.print("Enter a string : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.print("Enter the character whose first and last occurance you want to find : ");
        char character=sc.next().charAt(0);
        extremeOccurance(string,string.length()-1,-1,-1,character);
        sc.close();
    }
}