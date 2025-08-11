import java.util.*;

public class P80 {
    public static void occurance(String string,int index,char character){
        if(string.charAt(string.length()-index)==character){
            System.out.println("Character "+character+" occurs at index : "+(string.length()-index));
        }
        if(index==1){
            return;
        }
        occurance(string,index-1,character);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.print("Occurances are :\nEnter the element whose occurance you want to find out : ");
        char character=sc.next().charAt(0);
        occurance(string,string.length(),character);
        sc.close();
    }
}