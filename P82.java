import java.util.*;

public class P82 {
    public static int first=-1;
    public static int last=-1;
    public static void extremeOccurance(String string,int index,char character){
        if(index==string.length()){
            System.out.println("Character "+character+" occurs last at index : "+last);
            return;
        }
        if(string.charAt(index)==character){
            if(first<0){
                first=last=index;
                System.out.println("Character "+character+" occurs first at index : "+first);
            }else{
                last=index;
            }
        }
        extremeOccurance(string,index+1,character);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.print("Enter the character whose first and last occurance you want to find : ");
        char character=sc.next().charAt(0);
        extremeOccurance(string,0,character);
        sc.close();
    }
}