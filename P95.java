import java.util.*;

public class P95 {
    public static void subsequences(String string,int index,String newString){
        if(index==string.length()){
            System.out.println(newString);
            return;
        }
        subsequences(string,index+1,newString+string.charAt(index));
        subsequences(string,index+1,newString);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.println("The subsequences of the String "+string+" are ");
        subsequences(string,0,"");
        sc.close();
    }
}